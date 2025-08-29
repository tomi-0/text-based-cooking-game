package org.uob.a2.gameobjects;

import java.util.ArrayList;

/**
 * Represents the current state of the game, including the map and the player.
 * 
 * <p>
 * The game state contains all necessary information about the game's progress, such as
 * the player's status and the state of the game map.
 * </p>
 */
public class GameState {

    private Map map;
    private Player player;
    private ArrayList<Orders> orders;
    private int score;

    // Default constructor for GameState.
    public GameState(){};


    // Constructs a new GameState with the specified map and player.
    public GameState(Map map, Player player){
        this.map = map;
        this.player = player;
        orders = new ArrayList<>();
        createOrders(orders);
        score = 0;
    }


    // Retrieves the map associated with the current game state.
    public Map getMap(){
        return map;
    }


    // Retrieves the player associated with the current game state.
    public Player getPlayer(){
        return player;
    }

    // Retrieves score of player
    public int getScore(){
        return score;
    }

    // Adds value to current score
    public void updateScore(int value){
        score += value;
    }

    // creates all orders in game
    public static void createOrders(ArrayList<Orders> orders){
        String order1Recipe = """
                ────୨ৎ────────୨ৎ────────୨ৎ────
                Order 1:
                Chciken Burger & Fries:

                Ingrdients : Bun, Chicken, Potato

                Steps:
                1. Cook chicken (on pan).
                2. Create burger (combine items).
                3. Chop potato (use knife).
                4. Cook potato in fryer.
                5. Assemble burger and fries.
                ────୨ৎ────────୨ৎ────────୨ৎ────
                """;
        String order1House = "r7";
        Orders order1 = new Orders("dinner",order1Recipe, order1House, false);
        orders.add(order1);

        String order2Recipe = """
                ────୨ৎ────────୨ৎ────────୨ৎ────
                Order 2:
                Vanilla Cupcake:

                Ingrdients : Flour, Sugar, Egg, Milk

                Steps:
                1. Combine flour and sugar.
                2. Combine egg and milk.
                3. Combine wet and dry.
                4. Cook batter in oven to create cupcake.
                ────୨ৎ────────୨ৎ────────୨ৎ────
                """;
        String order2House = "r9";
        Orders order2 = new Orders("cupcake",order2Recipe, order2House, false);
        orders.add(order2);
    }

    // return list of all orders
    public ArrayList<Orders> getOrders(){
        return orders;
    }

    // returns true or false depnding if all orders are complete
    public boolean gameComplete(){
        for(Orders o: orders){
            if(o.getComplete()==false){
                return false;
            }
        }
        return true;
    }

    public String getTipScore(){
         // Finds if use has tip in inventory
         boolean tipFound = false;
         for(Item i:player.getInventory()){
             if(i.getName().equalsIgnoreCase("tip")){
                 tipFound = true;
             }
         }

        if (tipFound) {
             // Tip adds extra points to player's final score
             updateScore(20);
            return "\n"+"+20 points : Tip collected";
        } else {
            return "";
        }
    }
   
    /**
     * Returns a string representation of the game state, including the map and player details.
     *
     * @return a string describing the game state
     */
    @Override
    public String toString() {
        return "GameState {" +
               "map=" + (map != null ? map.toString() : "null") + ", " +
               "player=" + (player != null ? player.toString() : "null") +
               '}';
    }
}
