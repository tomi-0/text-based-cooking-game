package org.uob.a2.utils;

import java.io.*;
import java.nio.file.FileSystem;
import java.util.ArrayList;
import java.util.HashMap;

import org.uob.a2.gameobjects.*;

/**
 * Utility class for parsing a game state from a file.
 * 
 * <p>
 * This class reads a structured text file to create a {@code GameState} object,
 * including the player, map, rooms, items, equipment, features, and exits.
 * </p>
 */
public class GameStateFileParser {

    private static Player player;
    private static Map map;
    private static ArrayList<Room> rooms = new ArrayList<>();
    private static GameState gameState;
    private static boolean stateMade = true;
    private static String currentRoom;
    
    // keep track of room index
    private static int counter = -1;

    // General contructor
    public GameStateFileParser(){}
    
    
    // Parses a game state from the specified file.
    public static GameState parse(String filename){

    // Holds data read from file temporarily
    BufferedReader bufferedReader = null;

    try{
        // reads file 
        bufferedReader = new BufferedReader(new FileReader(filename));
        String line;
        ArrayList<String> text = new ArrayList<>();

        // reads file until line empty
        while ((line = bufferedReader.readLine()) != null) {
            
            // adds line read to text
            text.add(line);

            // Creates objects depending class type specified
            if(line.contains("player:")){
                // strips line of class type
                line = line.replace("player:", "");
                // converts text to a player object
                toPlayer(line);
            }
            else if(line.contains("map:")){
                line = line.replace("map:", "");
                currentRoom = line;
                // converts text to a map object
                toMap(currentRoom);
            }
            else if(line.contains("room:")){
                // counter to store room number in room array
                counter++;
                // turns text into string by splitting input into separate words using ','
                line = line.replace("room:", "");
                String[] input = line.split(",");
                // converts text to a room object
                toRoom(input);
            }
            else if(line.contains("equipment:")){
                // turns text into string by splitting input into separate words using ','
                line = line.replace("equipment:", "");
                String[] input = line.split(",");
                // converts text to an equipment object
                toEquipment(input);
            }
            else if(line.contains("container:")){
                // turns text into string by splitting input into separate words using ','
                line = line.replace("container:", "");
                String[] input = line.split(",");
                // converts text to a container object
                toContainer(input);
            }
            else if(line.contains("item:")){
                // turns text into string by splitting input into separate words using ','
                line = line.replace("item:", "");
                String[] input = line.split(",");
                // converts text to an item object
                toItem(input);
            }
            else if(line.contains("exit:")){
                // turns text into string by splitting input into separate words using ','
                line = line.replace("exit:", "");
                String[] input = line.split(",");
                // converts text to a exit object
                toExit(input);
            }
            else{
                //stateMade = false;
                break;
            }
        }
            bufferedReader.close();
        }

        catch (Exception e){
            System.out.println(e.getMessage());
        }

        
        if(stateMade==true){
            // sets current room to id of map in the file
            map.setCurrentRoom(currentRoom);
        }
         
        // creates game state object
        gameState = new GameState(map, player);
    
        return gameState;
    }



    // converts text to the relevant object

    public static void toPlayer(String line){
        player = new Player(line);
    }

    public static void toMap(String line){
        map = new Map();
        map.setCurrentRoom(line);
    }

    public static void toRoom(String[] input){
        Room newRoom = new Room(input[0].strip(), input[1], input[2],Boolean.parseBoolean(input[3]));
        rooms.add(newRoom);
        map.addRoom(newRoom);
    }

    public static void toItem(String[] input){
        Item newItem = new Item(input[0].strip(), input[1], input[2],Boolean.parseBoolean(input[3]));
        rooms.get(counter).addItem(newItem);
    }

    public static void toEquipment(String[] input){
        UseInformation useInformation = new UseInformation(false, input[4], input[5], input[6], input[7]);
        Equipment newEquipment = new Equipment(input[0].strip(), input[1], input[2],Boolean.parseBoolean(input[3]), useInformation);
        rooms.get(counter).addEquipment(newEquipment);
    }

    public static void toContainer(String[] input){
        Container newContainer = new Container(input[0].strip(), input[1], input[2],Boolean.parseBoolean(input[3]));
        rooms.get(counter).addFeature(newContainer);
    }

    public static void toExit(String[] input){
        Exit newExit = new Exit(input[0].strip(), input[1], input[2], input[3], Boolean.parseBoolean(input[4]));
        rooms.get(counter).addExit(newExit);
    }

   
}
