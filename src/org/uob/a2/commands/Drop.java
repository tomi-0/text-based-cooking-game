package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the drop command, allowing the player to drop an item from their inventory into the current room.
 * 
 * <p>
 * This command checks if the player possesses the specified item and, if so, removes it from their inventory
 * and adds it to the current room. If the player does not have the item, an error message is returned.
 * </p>
 */
public class Drop extends Command {

    // Creates a new Drop command for the specified item.
    public Drop(String item){
        commandType = CommandType.DROP;
        this.value = item;
    }


    // Returns a string representation of the drop command, including its type and the target item.
    @Override
    public String toString(){
        return commandType+" "+value; // ??
    }


    // Executes the drop command. If the player possesses the specified item, it is removed from their 
    // inventory and added to the current room. Otherwise, an error message is returned.
    public String execute(GameState gameState){

        // checks if object user want to drop is an item in their inventory
        if(gameState.getPlayer().hasItem(value)){
            for(int i=0; i<(gameState.getPlayer().getInventory().size()); i++){

                // if item in inventory is the item user want to drop
                if((gameState.getPlayer().getInventory().get(i).getName()).equals(value)){
                    Item removeItem = gameState.getPlayer().getInventory().get(i);
                    //removes item from player's inventory
                    gameState.getPlayer().getInventory().remove(removeItem);
                    
                    // adds removed item to current room
                    gameState.getMap().getCurrentRoom().addItem(removeItem);
                }
            }
            return "You drop: "+value;
        }

        // checks if object user want to drop is an equipment in their inventory
        else if(gameState.getPlayer().hasEquipment(value)){
            for(int i=0; i<(gameState.getPlayer().getEquipment().size()); i++){

                // if equipment in inventory is the item user want to drop
                if((gameState.getPlayer().getEquipment().get(i).getName()).equals(value)){
                    Equipment removeEquipment = gameState.getPlayer().getEquipment().get(i);
                    //removes item from player's inventory
                    gameState.getPlayer().getEquipment().remove(removeEquipment);
                    
                    // adds removed item to current room
                    gameState.getMap().getCurrentRoom().addEquipment(removeEquipment);
                    
                }
            }
            return "You drop: "+value;
            
        }
            
        else{
            return "You cannot drop "+value;
        }
    }
   
}
