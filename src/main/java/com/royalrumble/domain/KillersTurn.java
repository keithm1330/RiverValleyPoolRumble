package com.royalrumble.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class KillersTurn {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    private Tournament tournament;
    private Long playerId;
    private int turnNumber;
    private boolean potted;
    private Instant createdAt = Instant.now();

    public Long getId() { return id; }
    public Tournament getTournament() { return tournament; }
    public void setTournament(Tournament tournament) { this.tournament = tournament; }
    public Long getPlayerId() { return playerId; }
    public void setPlayerId(Long playerId) { this.playerId = playerId; }
    public int getTurnNumber() { return turnNumber; }
    public void setTurnNumber(int turnNumber) { this.turnNumber = turnNumber; }
    public boolean isPotted() { return potted; }
    public void setPotted(boolean potted) { this.potted = potted; }
    public Instant getCreatedAt() { return createdAt; }
}
