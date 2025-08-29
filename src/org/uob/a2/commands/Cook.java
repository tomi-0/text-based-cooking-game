package org.uob.a2.commands;

import java.util.ArrayList;

import org.uob.a2.gameobjects.*;

public class Cook extends Command {

    private String equipmentName;
    // Creates a new Cook command for the specified item.
    public Cook(String item, String equipmentName){
        this.value = item;
        this.equipmentName = equipmentName;
        commandType = CommandType.COOK;
    }


    // Returns a string representation of the cook command, including its type, equippment and the target item.
    @Override
    public String toString(){
        return commandType+" "+value+" on "+equipmentName; 
    }


    // Executes the cook command.
    public String execute(GameState gameState){

        if(gameState.getMap().getCurrentRoom().getName().equalsIgnoreCase("kitchen")){

            if (gameState.getPlayer().getEquipment(equipmentName)!=null) {
                String targetId = gameState.getPlayer().getEquipment(equipmentName).getUseInformation().getTarget();

                if(gameState.getPlayer().getItem(value)!=null){
                    if (targetId.equals(gameState.getPlayer().getItem(value).getId())) {
                        // remove value from inventory
                        Item removeItem = gameState.getPlayer().getItem(value);
                        gameState.getPlayer().getInventory().remove(removeItem);
    
                        // make result unhidden in room
                        String newiTemId = gameState.getPlayer().getEquipment(equipmentName).getUseInformation().getResult();
                        ArrayList<GameObject> objects = gameState.getMap().getCurrentRoom().getAll();
                        Item item = gameState.getMap().getCurrentRoom().getItem(newiTemId);
    
                        for(GameObject g: objects){
                            if(g.getId().equals(newiTemId)){
                                g.setHidden(false);
                                // removes from room
                                gameState.getMap().getCurrentRoom().getItems().remove(item);
                                // adds to inventory
                                gameState.getPlayer().getInventory().add(item);
                            }
                        }
    
                        // set equipment as used
                        gameState.getPlayer().getEquipment(equipmentName).getUseInformation().setUsed(true);

                        // updates score
                        gameState.updateScore(10);

                        // returns action message
                        return gameState.getPlayer().getEquipment(equipmentName).getUseInformation().getMessage()+"\n+10 points : Item cooked correctly";

                    }
                    else{
                        return "Invalud cook target";
                    }
                }
                else{
                    return "You need "+value+" first";
                }

            } else {
                return "You need a "+equipmentName;
            }
        }
        else{
            return "You must be in the kitchen";
        }
    }
}
