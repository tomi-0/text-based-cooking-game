package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the quit command, allowing the player to exit the game.
 * 
 * <p>
 * The quit command signals the end of the game session and provides a summary of the player's
 * current status before termination.
 * </p>
 */
public class Quit extends Command {

    // Creates a new Quit command.
    public Quit(){};


    // Executes the quit command. This implementation returns a game-over message
    // along with the player's current status.
    public String execute(GameState gameState){
        String output = new String();
        String items = "Items: ";
        String equipments = "Equipment: ";

        for(Item i: gameState.getPlayer().getInventory()){
            if(i.getName().equalsIgnoreCase("tip")){
                System.out.println("+20 points : Tip collected"+"\n");
                gameState.updateScore(20);
            }
        }

        // gets inventory items
        for(int i=0; i<gameState.getPlayer().getInventory().size(); i++){
            items += gameState.getPlayer().getInventory().get(i).getName()+"  ";
        }   

        // gets inventory equipment
        for(int i=0; i<gameState.getPlayer().getEquipment().size(); i++){
            equipments += gameState.getPlayer().getEquipment().get(i).getName()+"  ";
        }

        // final inventory output
        output = items+"\n"+equipments;
        
        // returns game over message
        return"""
                ────୨ৎ────────୨ৎ────────୨ৎ────
                  ⋆ ˚｡⋆୨ Game over:! ୧⋆ ˚｡⋆
                ────୨ৎ────────୨ৎ────────୨ৎ────
                """+
                "Score: "+String.valueOf(gameState.getScore())+"\n\n"
                +"Inventory: \n"+output.toLowerCase()+"\n"; 
        
        //return "Game over:"+"\n\n"+"Score: "+String.valueOf(gameState.getScore())+"\n\n"+"Inventory: \n"+output.toLowerCase()+"\n"; 
    }

 
}
