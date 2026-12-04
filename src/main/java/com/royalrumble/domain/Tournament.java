package com.royalrumble.domain;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity public class Tournament {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name; private int playerLimit; private int matchLengthMinutes; private String creatorKeyHash;
 @Enumerated(EnumType.STRING) private Status status=Status.REGISTRATION;
 private Instant createdAt=Instant.now(); private Long activeMatchId; private Long lastStandingPlayerId;
 @OneToMany(mappedBy="tournament",cascade=CascadeType.ALL,orphanRemoval=true) private List<Entrant> entrants=new ArrayList<>();
 @OneToMany(mappedBy="tournament",cascade=CascadeType.ALL,orphanRemoval=true) private List<GameMatch> matches=new ArrayList<>();
 public enum Status { REGISTRATION,LIVE,COMPLETE }
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public int getPlayerLimit(){return playerLimit;} public void setPlayerLimit(int v){playerLimit=v;} public int getMatchLengthMinutes(){return matchLengthMinutes;} public void setMatchLengthMinutes(int v){matchLengthMinutes=v;}
 public String getCreatorKeyHash(){return creatorKeyHash;} public void setCreatorKeyHash(String v){creatorKeyHash=v;}
 public Status getStatus(){return status;} public void setStatus(Status v){status=v;} public Instant getCreatedAt(){return createdAt;} public Long getActiveMatchId(){return activeMatchId;} public void setActiveMatchId(Long v){activeMatchId=v;}
 public Long getLastStandingPlayerId(){return lastStandingPlayerId;} public void setLastStandingPlayerId(Long v){lastStandingPlayerId=v;} public List<Entrant> getEntrants(){return entrants;} public List<GameMatch> getMatches(){return matches;}
}
