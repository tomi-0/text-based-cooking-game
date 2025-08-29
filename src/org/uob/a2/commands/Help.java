package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the help command, providing the player with instructions or information
 * about various topics related to the game.
 * 
 * <p>
 * The help command displays information on how to play the game, including details about 
 * available commands, their syntax, and their purpose.
 * </p>
 */
public class Help extends Command {

    // Creates a new Help command for the specified topic.
    public Help(String topic){
        commandType = CommandType.HELP;
        value = topic;
    }


    // Returns a string representation of the help command, including its type and topic.
    @Override
    public String toString(){
        return commandType+" "+value;
    }

    // Executes the help command. Provides detailed help information based on the 
    // specified topic or general game help if no specific topic is provided.
    public String execute(GameState gameState){
        String output;

        if (value==null){
            // general help statement
            output = """
                    Welcome to the game! 

                    Below are available commands:
                    - MOVE: move in a specific direction e.g. "move north"
                    - LOOK: look at features in the room or specific items/equipment. e.g. "look room"
                    - GET: picks up item or equipment from current room e.g. "get egg"
                    - DROP: drops item or equipment from inventory. e.g. "drop knife"
                    - USE: use item alone or on a feature or item. e.g. "use knife on potato"
                    - STATUS: check current status, map, inventory or info on equipment. e.g. "status player"
                    - HELP: displays help info in general or on spcific topic. e.g. "help move"
                    - COOK: will cook/fry an ingredient and place it in the kitchen.
                    - COMBINE: combines two items into new item or equipment.
                    - DELIVER: Delivers item to current room - if it is the correct house.
                    - QUIT: exits the game.
                    """;
            return output;
        }
        // help for move command
        else if(value.equals("move")){
            output = """
                    MOVE Command: 
                    Use the 'move' command with a direction
                    - move north
                    - move east
                    - move south
                    - move west
                    """;
            return output;
        }
        // help for look command
        else if(value.equals("look")){
            output = """
                    LOOK Command: 
                    Use the 'look' command using the following structure
                    - look <feature>
                    - look <item>
                    - look <room>
                    - look <equipment>
                    - look order : to view recipie of current order
                    - look address : to view delivery address of current order
                    """;
            return output;
        }
        // help for get command
        else if(value.equals("get")){
            output = """
                    GET Command: 
                    Use the 'get' command using the following structure
                    - get <item>
                    - get <equipment>
                    """;
            return output;
        }
        // help for drop command
        else if(value.equals("drop")){
            output = """
                    DROP Command: 
                    Use the 'drop' command using the following structure
                    - drop <item>
                    - drop <equipment>
                    """;
            return output;
        }
        // help for use command
        else if(value.equals("use")){
            output = """
                    USE Command: 
                    Use the 'use' command using the following structure
                    - use <equipment> on <item>
                    """;
            return output;
        }
        // help for status command
        else if(value.equals("status")){
            output = """
                    STATUS Command: 
                    Use the 'status' command with the following:
                    - status inventory
                    - status player
                    - status <item>
                    - status <equipment>
                    - status map
                    - status score
                    """;
            return output;
        }
        // help for combine command
        else if(value.equals("combine")){
            output = """
                    COMBINE Command: 
                    Use the 'combine' command using the following structure
                    - combine <item1> with <item2>
                    """;
            return output;
        }
        // help for cook command
        else if(value.equals("cook")){
            output = """
                    COOK Command: 
                    Use the 'cook' command using the following structure
                    - cook <item> on/in <equipment>
                    """;
            return output;
        }
        // help for deliver command
        else if(value.equals("deliver")){
            output = """
                    DELIVER Command: 
                    Use the 'deliver' command using the following structure
                    - deliver <item>
                    """;
            return output;
        }
        else{
            return "No help available for the topic: "+value;
        }
    }
    
}
