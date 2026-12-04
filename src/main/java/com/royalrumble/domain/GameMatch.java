package com.royalrumble.domain;
import jakarta.persistence.*; import java.time.Instant;
@Entity public class GameMatch {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(fetch=FetchType.LAZY) private Tournament tournament;
 private Long playerOneId; private Long playerTwoId; private Instant startedAt; private Instant completedAt; private Long winnerId; private Integer durationSeconds;
 public Long getId(){return id;} public Tournament getTournament(){return tournament;} public void setTournament(Tournament v){tournament=v;} public Long getPlayerOneId(){return playerOneId;} public void setPlayerOneId(Long v){playerOneId=v;}
 public Long getPlayerTwoId(){return playerTwoId;} public void setPlayerTwoId(Long v){playerTwoId=v;} public Instant getStartedAt(){return startedAt;} public void startClock(){if(startedAt==null)startedAt=Instant.now();} public void resetClock(){startedAt=null;} public Instant getCompletedAt(){return completedAt;}
 public void finish(Long id,int seconds){winnerId=id;durationSeconds=seconds;completedAt=Instant.now();} public Long getWinnerId(){return winnerId;} public Integer getDurationSeconds(){return durationSeconds;}
}
