package com.royalrumble.domain;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity public class Tournament {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name; private int playerLimit; private int matchLengthMinutes; private int startingLives=3; private int turnNumber; private Long currentTurnPlayerId; private String creatorKeyHash; @Column(columnDefinition="varchar(255) default 'KNOCKOUT'") private String tournamentFormat="KNOCKOUT"; @Column(columnDefinition="integer default 2") private int groupCount=2; @Column(columnDefinition="integer default 1") private int qualifiersPerGroup=1;
 @Enumerated(EnumType.STRING) private GameType gameType=GameType.RUMBLE;
 @Enumerated(EnumType.STRING) private Status status=Status.REGISTRATION;
 private Instant createdAt=Instant.now(); private Long activeMatchId; private Long lastStandingPlayerId;
 @OneToMany(mappedBy="tournament",cascade=CascadeType.ALL,orphanRemoval=true) private List<Entrant> entrants=new ArrayList<>();
 @OneToMany(mappedBy="tournament",cascade=CascadeType.ALL,orphanRemoval=true) private List<GameMatch> matches=new ArrayList<>();
 @OneToMany(mappedBy="tournament",cascade=CascadeType.ALL,orphanRemoval=true) private List<KillersTurn> killersTurns=new ArrayList<>();
 @OneToMany(mappedBy="tournament",cascade=CascadeType.ALL,orphanRemoval=true) private List<TournamentFixture> fixtures=new ArrayList<>();
 public enum Status { REGISTRATION,LIVE,COMPLETE }
 public enum GameType { RUMBLE,KILLERS,BRACKET }
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public int getPlayerLimit(){return playerLimit;} public void setPlayerLimit(int v){playerLimit=v;} public int getMatchLengthMinutes(){return matchLengthMinutes;} public void setMatchLengthMinutes(int v){matchLengthMinutes=v;}
 public GameType getGameType(){return gameType==null?GameType.RUMBLE:gameType;} public void setGameType(GameType v){gameType=v;} public int getStartingLives(){return startingLives<1?3:startingLives;} public void setStartingLives(int v){startingLives=v;} public int getTurnNumber(){return turnNumber;} public void setTurnNumber(int v){turnNumber=v;} public Long getCurrentTurnPlayerId(){return currentTurnPlayerId;} public void setCurrentTurnPlayerId(Long v){currentTurnPlayerId=v;}
 public String getTournamentFormat(){return tournamentFormat==null?"KNOCKOUT":tournamentFormat;} public void setTournamentFormat(String v){tournamentFormat=v;} public int getGroupCount(){return groupCount<2?2:groupCount;} public void setGroupCount(int v){groupCount=v;} public int getQualifiersPerGroup(){return qualifiersPerGroup<1?1:qualifiersPerGroup;} public void setQualifiersPerGroup(int v){qualifiersPerGroup=v;}
 public String getCreatorKeyHash(){return creatorKeyHash;} public void setCreatorKeyHash(String v){creatorKeyHash=v;}
 public Status getStatus(){return status;} public void setStatus(Status v){status=v;} public Instant getCreatedAt(){return createdAt;} public Long getActiveMatchId(){return activeMatchId;} public void setActiveMatchId(Long v){activeMatchId=v;}
 public Long getLastStandingPlayerId(){return lastStandingPlayerId;} public void setLastStandingPlayerId(Long v){lastStandingPlayerId=v;} public List<Entrant> getEntrants(){return entrants;} public List<GameMatch> getMatches(){return matches;} public List<KillersTurn> getKillersTurns(){return killersTurns;} public List<TournamentFixture> getFixtures(){return fixtures;}
}
