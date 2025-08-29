package org.uob.a2.commands;

import java.lang.reflect.Array;
import java.util.ArrayList;

import org.uob.a2.gameobjects.*;

/**
 * Represents the move command, allowing the player to navigate to a different room in the game world.
 * 
 * <p>
 * The move command checks if the specified direction corresponds to an available exit in the current room.
 * If a matching exit is found, the player's location is updated to the connected room.
 * </p>
 */
public class Move extends Command {
    
    // Creates a new Move command for the specified direction.
    public Move(String direction){
        commandType = CommandType.MOVE;
        value = direction;
    }


    // Returns a string representation of the move command, including its type and direction.
    @Override
    public String toString(){   
        return commandType.toString()+" "+value;
    }


    // Executes the move command. If the specified direction corresponds to an available exit in the current room
    // the player's location is updated to the connected room. Otherwise, no movement occurs.
    public String execute(GameState gameState){
        ArrayList<Exit> exit = gameState.getMap().getCurrentRoom().getExits();
        for(int i=0; i<exit.size(); i++){

            // if exit player enters is not hidden
            if(!exit.get(i).getHidden()){
                if(value.equals(exit.get(i).getName())){
                    // player can move to room indicated by exit 
                    gameState.getMap().setCurrentRoom(exit.get(i).getNextRoom());
                    //System.out.println(gameState.getMap().printMap(gameState)); ??
                    return "Moving towards "+value+"\n";
                }
            }
            else{
                return "No exit found in that direction.";
            }
        }

        return "No exit found in that direction.";
    }
  
}
