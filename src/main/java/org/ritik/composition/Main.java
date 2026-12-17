package org.ritik.composition;

public class Main {
    public static void main(String[] args) {
        House house = new House("Orai", "hall", "bedroom","kitchen","hallway","balcony");
        house.printRooms();

        house = null;



    }
}
