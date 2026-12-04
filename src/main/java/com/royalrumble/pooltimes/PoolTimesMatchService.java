package com.royalrumble.pooltimes;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.*;

@Service
public class PoolTimesMatchService {
    private final PoolTimesMatchRepository matches;

    public PoolTimesMatchService(PoolTimesMatchRepository matches) {
        this.matches = matches;
    }

    public record CreateInput(String playerOneName, String playerTwoName, int matchMinutes, int shotClockSeconds) {}
    public record CreatedMatch(PoolTimesMatch match, String creatorKey) {}

    @Transactional
    public CreatedMatch create(CreateInput input) {
        if (input == null || input.playerOneName() == null || input.playerOneName().isBlank())
            throw bad("Enter the first player's name.");
        if (input.playerTwoName() == null || input.playerTwoName().isBlank())
            throw bad("Enter the second player's name.");
        if (input.playerOneName().trim().equalsIgnoreCase(input.playerTwoName().trim()))
            throw bad("Enter two different player names.");
        if (input.matchMinutes() < 1 || input.matchMinutes() > 240)
            throw bad("Match time must be between 1 and 240 minutes.");
        if (input.shotClockSeconds() < 5 || input.shotClockSeconds() > 120)
            throw bad("Shot clock must be between 5 and 120 seconds.");

        String creatorKey = newCreatorKey();
        PoolTimesMatch match = new PoolTimesMatch();
        match.setPlayerOneName(input.playerOneName().trim());
        match.setPlayerTwoName(input.playerTwoName().trim());
        match.setMatchMinutes(input.matchMinutes());
        match.setShotClockSeconds(input.shotClockSeconds());
        match.setCreatorKeyHash(hash(creatorKey));
        return new CreatedMatch(matches.save(match), creatorKey);
    }

    @Transactional
    public PoolTimesMatch start(long id, String creatorKey) {
        PoolTimesMatch match = authorizeCreator(id, creatorKey);
        if (match.getStatus() != PoolTimesMatch.Status.READY)
            throw bad("This match has already started.");
        Instant now = Instant.now();
        match.setStatus(PoolTimesMatch.Status.LIVE);
        match.setMatchStartedAt(now);
        match.setShotClockStartedAt(now);
        return matches.save(match);
    }

    @Transactional
    public PoolTimesMatch resetShotClock(long id, String creatorKey) {
        PoolTimesMatch match = authorizeCreator(id, creatorKey);
        if (match.getStatus() != PoolTimesMatch.Status.LIVE)
            throw bad("Start the match before resetting the shot clock.");
        Instant now = Instant.now();
        if (!now.isBefore(match.getMatchStartedAt().plusSeconds(match.getMatchMinutes() * 60L)))
            throw bad("The match time has expired.");
        match.setShotClockStartedAt(now);
        return matches.save(match);
    }

    @Transactional
    public void delete(long id, String creatorKey) {
        PoolTimesMatch match = authorizeCreator(id, creatorKey);
        matches.delete(match);
    }

    public PoolTimesMatch get(long id) {
        return matches.findById(id).orElseThrow(() -> bad("Match not found."));
    }

    public List<PoolTimesMatch> all() {
        return matches.findAll().stream()
                .sorted(Comparator.comparing(PoolTimesMatch::getCreatedAt).reversed())
                .toList();
    }

    public Map<String, Object> view(PoolTimesMatch match) {
        Instant now = Instant.now();
        boolean live = match.getStatus() == PoolTimesMatch.Status.LIVE;
        long matchTotal = match.getMatchMinutes() * 60L;
        long shotTotal = match.getShotClockSeconds();
        long matchRemaining = live ? remaining(match.getMatchStartedAt(), matchTotal, now) : matchTotal;
        long shotRemaining = live ? remaining(match.getShotClockStartedAt(), shotTotal, now) : shotTotal;
        boolean expired = live && matchRemaining == 0;

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("id", match.getId());
        result.put("playerOneName", match.getPlayerOneName());
        result.put("playerTwoName", match.getPlayerTwoName());
        result.put("matchMinutes", match.getMatchMinutes());
        result.put("shotClockSeconds", match.getShotClockSeconds());
        result.put("status", match.getStatus());
        result.put("createdAt", match.getCreatedAt());
        result.put("matchStartedAt", match.getMatchStartedAt());
        result.put("shotClockStartedAt", match.getShotClockStartedAt());
        result.put("matchRemainingSeconds", matchRemaining);
        result.put("shotClockRemainingSeconds", shotRemaining);
        result.put("matchExpired", expired);
        result.put("serverNow", now);
        return result;
    }

    private long remaining(Instant startedAt, long totalSeconds, Instant now) {
        long elapsed = Math.max(0, Duration.between(startedAt, now).getSeconds());
        return Math.max(0, totalSeconds - elapsed);
    }

    private PoolTimesMatch authorizeCreator(long id, String key) {
        PoolTimesMatch match = get(id);
        if (key == null || key.isBlank() || match.getCreatorKeyHash() == null
                || !MessageDigest.isEqual(match.getCreatorKeyHash().getBytes(StandardCharsets.UTF_8),
                hash(key).getBytes(StandardCharsets.UTF_8))) {
            throw new SecurityException("Only the match creator can control this match.");
        }
        return match;
    }

    private String newCreatorKey() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private String hash(String value) {
        try {
            return Base64.getEncoder().encodeToString(MessageDigest.getInstance("SHA-256")
                    .digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 is unavailable.", exception);
        }
    }

    private IllegalArgumentException bad(String message) {
        return new IllegalArgumentException(message);
    }
}
