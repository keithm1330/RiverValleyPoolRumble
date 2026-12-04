package com.royalrumble.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class TournamentFixture {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    private Tournament tournament;
    @Enumerated(EnumType.STRING)
    private Stage stage;
    private Integer groupNumber;
    private int roundNumber;
    private int matchOrder;
    private Long playerOneId;
    private Long playerTwoId;
    private Long winnerId;
    private Instant completedAt;

    public enum Stage { GROUP, PLAYOFF }
    public Long getId() { return id; }
    public Tournament getTournament() { return tournament; }
    public void setTournament(Tournament tournament) { this.tournament = tournament; }
    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
    public Integer getGroupNumber() { return groupNumber; }
    public void setGroupNumber(Integer groupNumber) { this.groupNumber = groupNumber; }
    public int getRoundNumber() { return roundNumber; }
    public void setRoundNumber(int roundNumber) { this.roundNumber = roundNumber; }
    public int getMatchOrder() { return matchOrder; }
    public void setMatchOrder(int matchOrder) { this.matchOrder = matchOrder; }
    public Long getPlayerOneId() { return playerOneId; }
    public void setPlayerOneId(Long playerOneId) { this.playerOneId = playerOneId; }
    public Long getPlayerTwoId() { return playerTwoId; }
    public void setPlayerTwoId(Long playerTwoId) { this.playerTwoId = playerTwoId; }
    public Long getWinnerId() { return winnerId; }
    public void setWinnerId(Long winnerId) { this.winnerId = winnerId; }
    public Instant getCompletedAt() { return completedAt; }
    public boolean isComplete() { return completedAt != null; }
    public void complete(Long winnerId) { this.winnerId = winnerId; this.completedAt = Instant.now(); }
    public void reset() { playerOneId = null; playerTwoId = null; winnerId = null; completedAt = null; }
}
