package org.uob.a2.commands;

import java.util.ArrayList;
import java.util.Arrays;

import org.uob.a2.gameobjects.*;

/**
 * Represents the status command, allowing the player to retrieve information
 * about their inventory, specific items, or their overall status.
 * 
 * <p>
 * The status command can display a list of items in the player's inventory, 
 * provide details about a specific item, or show the player's general status.
 * </p>
 */
public class Status extends Command {

    // Creates a new Status command for the specified topic.
    public Status(String topic){
        commandType = CommandType.STATUS;
        value = topic;
    }


    // Returns a string representation of the status command, including its type and topic.
    @Override
    public String toString(){
        return commandType+" "+value;
    }


    //Executes the status command. Retrieves and displays information based on the specified topic.
    public String execute(GameState gameState){
        if(value.equals("inventory")){
            String output = new String();
            String items = "Inventory: ";
            String equipments = "Equipment: ";

            // returns all items in inventory
            for(int i=0; i<gameState.getPlayer().getInventory().size(); i++){
                items += gameState.getPlayer().getInventory().get(i).getName()+"  ";
            }   

            // returns all equpment in inventory
            for(int i=0; i<gameState.getPlayer().getEquipment().size(); i++){
                equipments += gameState.getPlayer().getEquipment().get(i).getName()+"  ";
            }

            output = items+"\n"+equipments;
            // returns all items and equipment in inventory
            return output;
        }
        // if it's an item resturns its description
        else if(gameState.getPlayer().hasItem(value)){
            return gameState.getPlayer().getItem(value).getDescription();
        }
        // returns player's name and score
        else if(value.equals("player")){
            return "Player: "+gameState.getPlayer().getName()+"\nScore: "+gameState.getScore();
        }
        // returns grpahic of map with user's location
        else if(value.equals("map")){
            return gameState.getMap().printMap(gameState);
        }
        // returns current score
        else if(value.equals("score")){
            return "Score: "+String.valueOf(gameState.getScore());
        }
        // if it's an equipment resturns its description
        else if(gameState.getPlayer().hasEquipment(value)){
            return gameState.getPlayer().getEquipment(value).getDescription();
        }
        else{
            return "";
            //return "No status for "+value;
        }
        
    }

    



  
}
