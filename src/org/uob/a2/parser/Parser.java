package org.uob.a2.parser;

import java.util.ArrayList;

import org.uob.a2.commands.*;

/**
 * The {@code Parser} class processes a list of tokens and converts them into {@code Command} objects
 * that can be executed by the game.
 * 
 * <p>
 * The parser identifies the type of command from the tokens and creates the appropriate command object.
 * If the command is invalid or incomplete, a {@code CommandErrorException} is thrown.
 * </p>
 */
public class Parser {

    //private ArrayList<Token> tokeans;
    public Parser(){};

    
    // Parses a list of tokens into a Command object.
    public Command parse(ArrayList<Token> tokens) throws CommandErrorException{
        // if tokens contains EOL and length <= 2 then command is incomplete (if it's not HELP or QUIT command)
        if(( ((tokens.get(tokens.size()-1).getTokenType().toString().toLowerCase().contains("eol") && tokens.size()<=2)  ||  tokens.size()<2  ) &&  (!(tokens.get(0).getTokenType().toString().toLowerCase().contains("help"))) &&  (!(tokens.get(0).getTokenType().toString().toLowerCase().contains("quit")))    )){
            throw new CommandErrorException("Incomplete command");
        }
        // if tokens length < 5 and not of type cook or combine then it means command is incomplete (includes EOL)
        else if( (tokens.size()<5) && ( (tokens.get(0).getTokenType().equals(TokenType.COOK)) || (tokens.get(0).getTokenType().equals(TokenType.COMBINE))  )){
            throw new CommandErrorException("Incomplete command");
        }
        // if complete then crate new command
        else{
            Command command = convert(tokens);
            if(command==null){
                // if command doesn't exist
                throw new CommandErrorException("Invalid command");
            }
            else{
                return command;
            }
        }

    }

    public static Command convert(ArrayList<Token> tokens){
        Token first = tokens.get(0);

        // creates new command depending of token and value of tokens in command
        switch (first.getTokenType()) {
            case MOVE: return new Move(tokens.get(1).getValue());

            case HELP: return new Help(tokens.get(1).getValue());

            case QUIT: return new Quit();

            // checks length of use command if not complete then error message thrown
            case USE: if (tokens.size()<4){
                return new Use(tokens.get(1).getValue(), null);
            }
            else{
                return new Use(tokens.get(1).getValue(), tokens.get(3).getValue());
            }

            case GET: return new Get(tokens.get(1).getValue());

            case LOOK: return new Look(tokens.get(1).getValue());

            case DROP: return new Drop(tokens.get(1).getValue());

            case STATUS: return new Status(tokens.get(1).getValue());

            case COOK: return new Cook(tokens.get(1).getValue() ,tokens.get(3).getValue());

            case COMBINE: return new Combine(tokens.get(1).getValue() ,tokens.get(3).getValue());

            case DELIVER: return new Deliver(tokens.get(1).getValue());

            default: return null;
        }
    }    
 
}
