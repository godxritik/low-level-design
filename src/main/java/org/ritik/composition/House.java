package org.ritik.composition;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class House {
    private final String address;
    private final List<Room> rooms = new ArrayList<>();
    public House(String address, String... roomNames){
        this.address = address;
        for (String roomName : roomNames){
            rooms.add(new Room(roomName));
        }
    }

    public void printRooms(){
        System.out.println("house at : " + address + " has : ");
        for (Room r : rooms){
            System.out.print(r.getName() + " ");
        }
        System.out.println();
    }

    public List<Room> getRooms(){
        return Collections.unmodifiableList(rooms);
    }
}
