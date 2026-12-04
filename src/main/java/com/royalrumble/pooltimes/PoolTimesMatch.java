package com.royalrumble.pooltimes;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "pool_times_match")
public class PoolTimesMatch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String playerOneName;

    @Column(nullable = false)
    private String playerTwoName;

    @Column(nullable = false)
    private int matchMinutes;

    @Column(nullable = false)
    private int shotClockSeconds;

    @Column(nullable = false)
    private String creatorKeyHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.READY;

    private Instant createdAt = Instant.now();
    private Instant matchStartedAt;
    private Instant shotClockStartedAt;

    public enum Status { READY, LIVE }

    public Long getId() { return id; }
    public String getPlayerOneName() { return playerOneName; }
    public void setPlayerOneName(String value) { playerOneName = value; }
    public String getPlayerTwoName() { return playerTwoName; }
    public void setPlayerTwoName(String value) { playerTwoName = value; }
    public int getMatchMinutes() { return matchMinutes; }
    public void setMatchMinutes(int value) { matchMinutes = value; }
    public int getShotClockSeconds() { return shotClockSeconds; }
    public void setShotClockSeconds(int value) { shotClockSeconds = value; }
    public String getCreatorKeyHash() { return creatorKeyHash; }
    public void setCreatorKeyHash(String value) { creatorKeyHash = value; }
    public Status getStatus() { return status; }
    public void setStatus(Status value) { status = value; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getMatchStartedAt() { return matchStartedAt; }
    public void setMatchStartedAt(Instant value) { matchStartedAt = value; }
    public Instant getShotClockStartedAt() { return shotClockStartedAt; }
    public void setShotClockStartedAt(Instant value) { shotClockStartedAt = value; }
}
