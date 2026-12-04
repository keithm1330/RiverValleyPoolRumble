package com.royalrumble.api;

import com.royalrumble.domain.Tournament;
import com.royalrumble.service.TournamentService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

@RestController
@RequestMapping("/api/admin/tournaments")
public class AdminController {
    private final TournamentService service;
    private final String superuserKey;

    public AdminController(TournamentService service,
            @Value("${royalrumble.superuser-key:}") String superuserKey) {
        this.service = service;
        this.superuserKey = superuserKey;
    }

    @GetMapping
    public List<Map<String,Object>> all(@RequestHeader(value="X-Superuser-Key", required=false) String key) {
        authenticate(key);
        return service.all().stream().map(this::summary).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id,
            @RequestHeader(value="X-Superuser-Key", required=false) String key) {
        authenticate(key);
        service.deleteAny(id);
        return ResponseEntity.noContent().build();
    }

    private void authenticate(String supplied) {
        if (superuserKey == null || superuserKey.isBlank()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Set ROYAL_RUMBLE_SUPERUSER_KEY to enable superuser access.");
        }
        if (supplied == null || !MessageDigest.isEqual(
                superuserKey.getBytes(StandardCharsets.UTF_8), supplied.getBytes(StandardCharsets.UTF_8))) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Superuser key is incorrect.");
        }
    }

    private Map<String,Object> summary(Tournament t) {
        Map<String,Object> map = new LinkedHashMap<>();
        map.put("id", t.getId()); map.put("name", t.getName()); map.put("status", t.getStatus());
        map.put("playerCount", service.players(t.getId()).size());
        map.put("playerLimit", t.getPlayerLimit()); map.put("matchCount", service.games(t.getId()).size());
        map.put("gameType", t.getGameType()); map.put("turnCount", service.turns(t.getId()).size());
        return map;
    }
}
