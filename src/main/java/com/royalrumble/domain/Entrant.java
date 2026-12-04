package com.royalrumble.domain;
import jakarta.persistence.*;
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"tournament_id","normalizedName"})) public class Entrant {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(fetch=FetchType.LAZY) private Tournament tournament;
 private String name; private String normalizedName; @Column(length=2000000) private String avatarData; private int wins; private boolean eliminated; private boolean withdrawn; private int entryOrder;
 public Long getId(){return id;} public Tournament getTournament(){return tournament;} public void setTournament(Tournament v){tournament=v;}
 public String getName(){return name;} public void setName(String v){name=v;normalizedName=v.trim().toLowerCase();} public String getAvatarData(){return avatarData;} public void setAvatarData(String v){avatarData=v;}
 public int getWins(){return wins;} public void addWin(){wins++;} public boolean isEliminated(){return eliminated;} public void setEliminated(boolean v){eliminated=v;} public boolean isWithdrawn(){return withdrawn;} public void setWithdrawn(boolean v){withdrawn=v;} public int getEntryOrder(){return entryOrder;} public void setEntryOrder(int v){entryOrder=v;}
}
