package org.ritik.aggregation;

public class Player {
    private final String name;
    private Team team;

    public  Player(String name){
        this.name = name;
    }

    public void setTeam(Team team){
        this.team = team;
    }

    public void printTeam(){
        System.out.println(team.getName());
    }

    public String getName(){
        return name;
    }

}
