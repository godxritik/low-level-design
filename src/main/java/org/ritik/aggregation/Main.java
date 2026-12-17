package org.ritik.aggregation;

public class Main {
    public static void main(String[] args) {
        Player p1 = new Player("Ritik");
        Player p2 = new Player("Aditya");

        Team t1 = new Team("Titans");

        t1.addPlayer(p1);
        t1.addPlayer(p2);

        t1.disband();
        t1.printTeamPlayers();
        t1 = null;

        Team india = new Team("India");
        india.addPlayer(p1);
        india.addPlayer(p2);
        india.printTeamPlayers();
    }
}
