package org.ritik.aggregation;

import java.util.*;

public class Team {
    private final String name;
    private final List<Player> players = new ArrayList<>();

    public Team(String name){
        this.name = name;
    }

    public void addPlayer(Player player){
        players.add(player);
        player.setTeam(this);
    }

    public void printTeamPlayers(){
        System.out.println("Team ---" + name + "--- players : ");
        for (Player pl : players){
            System.out.print(pl.getName() + " ") ;
        }
        System.out.println();
    }

    public void disband(){
        players.clear();
    }

    public String getName(){
        return name;
    }

}
