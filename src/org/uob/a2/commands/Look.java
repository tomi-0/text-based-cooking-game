package org.uob.a2.commands;

import java.util.ArrayList;

import org.uob.a2.gameobjects.*;

/**
 * Represents the look command, allowing the player to examine various elements of the game world.
 * 
 * <p>
 * The look command can provide details about the current room, its exits, features, or specific items and equipment.
 * Hidden objects are not included in the output unless explicitly revealed.
 * </p>
 */
public class Look extends Command {

    // Creates a new Look command for the specified target.
    public Look(String target){
        commandType = CommandType.LOOK;
        value = target;
    }


    // Returns a string representation of the look command, including its type and target.
    @Override
    public String toString(){
        return  commandType+" "+value;
    }

    
    // Executes the look command. Provides descriptions based on the specified target:
    public String execute(GameState gameState){
        Room room = gameState.getMap().getCurrentRoom();
        String message = "";

        ArrayList<GameObject> objects = gameState.getMap().getCurrentRoom().getAll();

        // returns description of all features and game objects in current room
        if(value.equals("room")){
            message = room.getDescription()+"\n\n";
        
            for(int i=0; i<room.getAll().size(); i++){
                if(room.getAll().get(i).getHidden()==false){
                    message += room.getAll().get(i).getName()+"\t: "+room.getAll().get(i).getDescription()+"\n";
                }
            }
            return message;
        }
        // returns description of all exits in current room
        else if(value.equals("exits")){
            for(int i=0; i<room.getExits().size(); i++){
                if(!room.getExits().get(i).getHidden()){
                    message += room.getExits().get(i).getDescription()+"\n";
                }
            }
            return "The available exits are:\n"+message;
        }
        // returns description of all features in current room
        else if(value.equals("features")){
            for(int i=0; i<room.getFeatures().size(); i++){
                if(!room.getFeatures().get(i).getHidden()){
                    message += room.getFeatures().get(i).getDescription()+"\n";
                }
                
            }
            return "You also see:\n"+message;
        }
        // returns recipe of current order
        else if(value.equals("order")){
            for(Orders o: gameState.getOrders()){
                if(o.getComplete()==false){
                    message += o.getOrderRecpie();
                    break;
                }
            }
            return message;
        }
        // returns deliver address of current order
        else if(value.equals("address")){
            for(Orders o: gameState.getOrders()){
                if(o.getComplete()==false){
                    message += "Deliver to: "+gameState.getMap().getRoom(o.getHouse()).getDescription();
                    break;
                }
            }
            return message;
        }
        else{
            // will display description of game object user enters if it exists
            //boolean found = false;
            for(GameObject g: objects){
                if(value.equalsIgnoreCase(g.getName()) && (g.getHidden()==false)){
                    message += g.getDescription()+"\n";
                    //found = true;
                    break;
                }
            }

            for(Item i: gameState.getPlayer().getInventory()){
                if(value.equalsIgnoreCase(i.getName()) && (i.getHidden()==false)){
                    message += i.getDescription()+"\n";
                    //found = true;
                    break;
                }
            }

            for(Equipment e: gameState.getPlayer().getEquipment()){
                if(value.equalsIgnoreCase(e.getName()) && (e.getHidden()==false)){
                    message += e.getDescription()+"\n";
                    //found = true;
                    break;
                }
            }

            /* 
            if(found==false){
                return value+" not found.\nDid you mean \"status "+value+"\" ?";
            }
            */

            return message;
        }

    }
    
   
}
