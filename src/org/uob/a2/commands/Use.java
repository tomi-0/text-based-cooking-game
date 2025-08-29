package org.uob.a2.commands;

import java.util.ArrayList;

import org.uob.a2.Game;
import org.uob.a2.gameobjects.*;

/**
 * Represents the use command, allowing the player to use equipment on a specific target in the game.
 * 
 * <p>
 * The use command checks if the player has the specified equipment and whether it can interact with
 * the target. The target can be a feature, item, or the current room, depending on the game context.
 * </p>
 */
public class Use extends Command {

    private String equipmentName;

    // Creates a new Use command for the specified equipment and target.
    public Use(String equipmentName, String target){
        this.equipmentName = equipmentName;
        commandType = CommandType.USE;
        value = target;
    }


    // Returns a string representation of the use command, 
    // including its type, equipment, and target.
    @Override
    public String toString(){
        String output;
        if(value==null){
            output = commandType+" "+equipmentName;
        }
        else{
            output = commandType+" "+equipmentName+" on "+value;
        }
        return output;
    }


    // Executes the use command. Checks if the player has the specified equipment
    // and whether the equipment can interact with the target.
    //If valid the equipment is used on the target.

    public String execute(GameState gameState){
        // if equipment user enters exists in their inventory
        if(gameState.getPlayer().getEquipment(equipmentName)!=null){

            Equipment equipment = gameState.getPlayer().getEquipment(equipmentName);
            if(!equipment.getUseInformation().isUsed()){

                GameObject object = gameState.getPlayer().getItem(value);
                Feature feature = gameState.getMap().getCurrentRoom().getFeatureByName(value);

                // uses equipment on item
                if (object!=null) {
                    if(equipment.getUseInformation().getTarget().equals(object.getId())){
                        // remove item from inventory
                        gameState.getPlayer().getInventory().remove(object);
                        // reveal result
                        String hiddenItemId = gameState.getPlayer().getEquipment(equipmentName).getUseInformation().getResult();
                        ArrayList<GameObject> objects= gameState.getMap().getCurrentRoom().getAll();

                        for(GameObject g: objects){
                            if (g.getId().equals(hiddenItemId)) {
                                g.setHidden(false);
                                //add to inventory
                                gameState.getPlayer().addItem(gameState.getMap().getCurrentRoom().getItem(hiddenItemId));
                                //remove from room
                                gameState.getMap().getCurrentRoom().getItems().remove(gameState.getMap().getCurrentRoom().getItem(hiddenItemId));
                            }
                        }
                        // mark equipment as used
                        gameState.getPlayer().getEquipment(equipmentName).getUseInformation().setUsed(true);

                        // updates score
                        gameState.updateScore(10);

                        //return message
                        return gameState.getPlayer().getEquipment(equipmentName).getUseInformation().getMessage()+"\n+10 points : Used equipment";
                    }
                    else{
                        return "Invalid use target";
                    }
                } 
                // uses equipment on container
                else if(feature!=null){
                    if(equipment.getUseInformation().getTarget().equals(feature.getId())){
                        // reveal result
                        String hiddenItemId = gameState.getPlayer().getEquipment(equipmentName).getUseInformation().getResult();
                        ArrayList<GameObject> objects= gameState.getMap().getCurrentRoom().getAll();

                        for(GameObject g: objects){
                            if (g.getId().equals(hiddenItemId)) {
                                g.setHidden(false);
                                //add to inventory
                                gameState.getPlayer().addItem(gameState.getMap().getCurrentRoom().getItem(hiddenItemId));
                                //remove from room
                                gameState.getMap().getCurrentRoom().getItems().remove(gameState.getMap().getCurrentRoom().getItem(hiddenItemId));
                            }
                        }
                        // mark equipment as used
                        gameState.getPlayer().getEquipment(equipmentName).getUseInformation().setUsed(true);

                        // updates score
                        gameState.updateScore(10);

                        //return message
                        return gameState.getPlayer().getEquipment(equipmentName).getUseInformation().getMessage()+"\n+10 points : Used equipment";
                    }
                    else{
                        return "Invalid use target";
                    }
                }
                else {
                    return "Invalid use target - not in inventory or a feature";  
                }

            }
            else{
                return "You have already used "+equipmentName;  
            }
        }
        else{
            return "You do not have "+equipmentName;
        }

    }
}
