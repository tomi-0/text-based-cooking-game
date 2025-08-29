package org.uob.a2.gameobjects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.io.*;
import java.lang.reflect.Array;
import java.nio.file.*;

import org.uob.a2.utils.*;
//import org.xml.sax.SAXException;

/**
 * Represents the game map, which consists of a collection of rooms and the current room the player is in.
 * 
 * <p>
 * The map allows for navigation between rooms, adding new rooms, and managing the current room context.
 * </p>
 */
public class Map {

    private Room currentRoom;
    private ArrayList<Room> rooms;
    //private ArrayList<HashMap<Integer, Room>> rooms;
    //private ArrayList<HashSet<Room>> rooms;
    //private ArrayList<HashMap<Integer, Room>> rooms;

    // Contructs a new, empty Map
    public Map(){
        this.rooms = new ArrayList<>();
        //rooms = new ArrayList<HashSet<Room>>();
        //rooms = new ArrayList<HashMap<Integer, Room>>();
        //rooms = new ArrayList<>();
    }


    // Retrieves the current room the player is in
    public Room getCurrentRoom(){
        return currentRoom;
    }


    // Adds a room to the map.
    public void addRoom(Room room){
        // creates hashmap of room with it's id as the key
        rooms.add(room);
        //HashMap<Integer, Room> map = new HashMap<>();
        //map.put(room.getId().hashCode(), room);
        //rooms.add(map);
    }


    // Sets the current room based on the provided room ID.
    
    public void setCurrentRoom(String roomId){
        for(int i=0; i<rooms.size(); i++){
            if((rooms.get(i).getId()).equals(roomId)){
                currentRoom = rooms.get(i);
            }
        }
    }

    // XTRA
    // Retrieves all rooms in map
    public ArrayList<Room> getAll(){
        ArrayList<Room> allRooms = new ArrayList<>();
        allRooms.addAll(rooms);
        return rooms;

    }

    //retrieves a specific room using room Id
    public Room getRoom(String roomId){
        for(Room r: rooms){
            if(r.getId().equals(roomId)){
                return r;
            }
        }
        return null;
    }
    
    /**
     * Returns a string representation of the map, including all rooms.
     *
     * @return a string describing the map and its rooms
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("Map:\n");
        for (Room r : this.rooms) {
            out.append(r.toString()).append("\n");
        }
        return out.toString();
    }

    // prints out a map graphic
    public String printMap(GameState gameState){
        String playerPosStr = gameState.getMap().getCurrentRoom().getId();
        playerPosStr = playerPosStr.replaceAll("r", "");
        int playerPos = Integer.parseInt(playerPosStr);

        // grassland areas
        ArrayList<Integer> grass = new ArrayList<>();
        grass.addAll(Arrays.asList(2,4,6,10,12,15,21,25));
        
        // path areas/rooms
        ArrayList<Integer> path = new ArrayList<>();
        path.addAll(Arrays.asList(8,13,17,18,19));
        
        // house rooms
        ArrayList<Integer> house = new ArrayList<>();
        house.addAll(Arrays.asList(7,9));

        // player symbol to track movement
        char player = '웃';
        String displayedMap = new String();

        // map of number correlating to room id's
        int[][] map = {
            {1, 2, 3, 4, 5},
            {6, 7, 8, 9, 10},
            {11, 12, 13, 14, 15},
            {16, 17, 18, 19, 20},
            {21, 22, 23, 24, 25}
        };

        // will display relevant symbol depending on room type
        for(int i=0; i<5; i++){
            for(int j=0; j<5; j++){
                if(map[i][j]== playerPos){
                    displayedMap += player;
                }
                else if(grass.contains(map[i][j])){
                    displayedMap+=("\u001B[32m"+'ᨒ'+"\u001B[0m"+""+" ");
                }
                else if(path.contains(map[i][j])){
                    displayedMap += '.'+" ";
                }
                else if(house.contains(map[i][j])){
                    displayedMap+=("\u001B[38;5;52m"+'☎'+"\u001B[0m"+""+" ");
                }
                else if(map[i][j]==22){
                    displayedMap += 'B'+" ";
                }
                else if(map[i][j]==23){
                    displayedMap += 'K'+" ";
                }
                else if(map[i][j]==24){
                    displayedMap += 'M'+" ";
                }
                else{
                    displayedMap+=("\u001B[95m"+'✿'+"\u001B[0m"+""+" ");
                }
            }
            // creates new line for each row
            displayedMap += "\n";
        }

        // returns map graphic
        return displayedMap;
    }

}

