package org.uob.a2;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

import org.uob.a2.commands.*;
import org.uob.a2.gameobjects.*;
import org.uob.a2.parser.*;
import org.uob.a2.utils.*;

/**
 * Main class for the game application. Handles game setup, input parsing, and game execution.
 * 
 * <p>
 * This class initializes the game state, reads user input, processes commands, and maintains the game loop.
 * </p>
 */
public class Game {

    private static GameState gameState;
    private static Scanner scanner;
    private static Parser parser;
    private static Tokeniser tokeniser;

    // Constructor
    public Game(){};
    
    // The main entry point for the game. Sets up the game and starts it.
    public static void main(String[] args){
        setup();
        start();
    }

    // Sets up the game by initializing the game state, scanner, parser, and tokeniser.
    // Loads the game data from a file and prepares the initial state.
    public static void setup(){
        //file for vscode
        gameState = GameStateFileParser.parse("data/game.txt");

        scanner = new Scanner(System.in);
        parser = new Parser();
        tokeniser = new Tokeniser();    
    }

    // Starts the game loop. Continuously reads input, tokenises it, 
    // and processes commands until the user decides to quit.
    public static void start(){

        // String to hold user input
        String input = new String();

        //Start message
        System.out.println("""

                    Game successfully loaded!

                    ────୨ৎ────────୨ৎ────────୨ৎ────────୨ৎ────────୨ৎ────
                    ⋆ ˚｡⋆୨ Welcome To Our Newest Private Chef! ୧⋆ ˚｡⋆
                    ────୨ৎ────────୨ৎ────────୨ৎ────────୨ৎ────────୨ৎ────

                    You find yourself in a cozy kitchen.
                    Everything around you invites creativity — it's time to get cooking! 

                    An order from your client has arrived! - Enter "look order".
                    """);

        System.out.println(gameState.getMap().printMap(gameState));

        // while user has not entered 'quit' and game not complete game will continue
        while( (!input.equalsIgnoreCase("quit")) && (gameState.gameComplete()==false)){

            // collects user input for each turn
            System.out.print("\n(づ๑•ᴗ•๑)づ     ");
            input = scanner.nextLine();
            
            tokeniser.tokenise(input);
            System.out.println(input+"\n");
            for(int i=0; i<tokeniser.getTokens().size(); i++){
                //System.out.print(tokeniser.getTokens().get(i).getTokenType()+" ");
            }
            
            try{
                Command command = parser.parse(tokeniser.getTokens());
                //System.out.println(command);
                turn(command);
            }
            catch (CommandErrorException e){
                System.out.println(e);
            }

        }

        // Game complete message displayed once game complete
        if(gameState.gameComplete()==true){
            System.out.println(gameState.getTipScore());
            System.out.println("""

                        ────୨ৎ────────୨ৎ────────୨ৎ────
                        ⋆ ˚｡⋆୨ Game Complete! ୧⋆ ˚｡⋆
                        ────୨ৎ────────୨ৎ────────୨ৎ────
                        """);
            System.out.println("Final Score: "+gameState.getScore()+"\n");
        }

        // closes input scanner
        scanner.close();
    }

    // Processes a single game turn based on the provided command.
    public static void turn(Command command){
        System.out.println(command.execute(gameState));
    }

    // Checks if game is complete
    public static boolean complete(){
        return gameState.gameComplete();
    }



}
