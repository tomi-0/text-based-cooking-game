package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the get command, allowing the player to pick up an item from the current room and add it to their inventory.
 * 
 * <p>
 * This command checks if the specified item is present in the current room. If the item exists and the player
 * does not already have it, the item is added to the player's inventory and removed from the room. Otherwise,
 * an appropriate message is returned.
 * </p>
 */
public class Get extends Command {

    // Creates a new Get command for the specified item.
    public Get(String item){
        commandType = CommandType.GET;
        value = item;
    }


    //Returns a string representation of the get command, including its type and the target item.
    public String toString(){
        return commandType+" "+value;
    }


    // Executes the get command. If the specified item is present in the current room and the player does not already have it,
    // the item is added to the player's inventory. Otherwise, an appropriate message is returned.
    public String execute(GameState gameState){
        Item item = gameState.getMap().getCurrentRoom().getItemByName(value);
        Equipment equipment = gameState.getMap().getCurrentRoom().getEquipmentByName(value);

        // checks if the item user wants to get exists in current room and not hidden
        if ((item!=null) && !(gameState.getMap().getCurrentRoom().getItemByName(value).getHidden()) ) {

            // checks if user already has item
            if (!gameState.getPlayer().hasItem(value)) {
                // adds item to inventory
                gameState.getPlayer().getInventory().add(item);
                // removes item from current room
                gameState.getMap().getCurrentRoom().getItems().remove(item);
                return "You pick up: "+value;
            }
            return "You already have "+value;
        }

        // checks if the equipment user wants to get exists in current room and not hidden
        else if ((equipment!=null) && !(gameState.getMap().getCurrentRoom().getEquipmentByName(value).getHidden())) {

            // checks if user already has equipment
            if (!gameState.getPlayer().hasEquipment(value)) {
                // adds equipment to equipments
                gameState.getPlayer().getEquipment().add(equipment);
                // removes equipment from room
                gameState.getMap().getCurrentRoom().getEquipments().remove(equipment);   
                return "You pick up: "+value;
            }
            return "You already have "+value;
        }

        else{
            return "No "+value+" to get.";
        }
    }
   
}
