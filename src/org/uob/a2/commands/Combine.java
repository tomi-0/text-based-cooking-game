package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

public class Combine extends Command {

    private String item1,item2;
    // Creates a new Combine command for the specified items.
    public Combine(String item1, String item2){
        this.item1 = item1;
        this.item2 = item2;
        commandType = CommandType.COMBINE;
    }


    // Returns a string representation of the combine command, including its type and the target items.
    @Override
    public String toString(){
        return commandType+" "+item1+" with "+item2; 
    }


    // Executes the combine command.
    public String execute(GameState gameState){

        if (gameState.getMap().getCurrentRoom().getName().equals("kitchen")) {
            if( (gameState.getPlayer().getItem(item1)!=null) && (gameState.getPlayer().getItem(item2)!=null) ){
                // creates new items based on items entered by user in any order
                if( (item1.equals("chicken") || item2.equals("chicken")) && (item1.equals("bun") || item2.equals("bun")) ){
                    makeBurger(gameState);
                }
                else if( (item1.equals("burger") || item2.equals("burger")) && (item1.equals("fries") || item2.equals("fries")) ){
                    makeMeal(gameState);
                }
                else if( (item1.equals("flour") || item2.equals("flour")) && (item1.equals("sugar") || item2.equals("sugar")) ){
                    makeDry(gameState);
                }
                else if( (item1.equals("milk") || item2.equals("milk")) && (item1.equals("egg") || item2.equals("egg")) ){
                    makeWet(gameState);
                }
                else if( (item1.equals("dry") || item2.equals("dry")) && (item1.equals("wet") || item2.equals("wet")) ){
                    makeBatter(gameState);
                }
                else{
                    // decreases score by 5 if combination is invalid
                    gameState.updateScore(-5);
                    return "These items can't be combined"+"\n-5 points : Incorrect combination";
                }
    
                //remove item1 & item2 from inventory
                Item removeItem1 = gameState.getPlayer().getItem(item1);
                Item removeItem2 = gameState.getPlayer().getItem(item2);
                gameState.getPlayer().getInventory().remove(removeItem1);
                gameState.getPlayer().getInventory().remove(removeItem2);
                
                // updates score
                gameState.updateScore(10);
                return "New item created - check inventory"+"\n+10 points : Correct combination";
            }
            else{
                return "You don't have "+item1+" and "+item2;
            }
        } else {
            return "You must be in the kitchen";
        }
    }

    public static void makeBurger(GameState gameState){
        //reveals hidden item
        gameState.getMap().getCurrentRoom().getItemByName("burger").setHidden(false);
        addAndRemoveItem(gameState, "burger");
    }

    public static void makeMeal(GameState gameState){
        //reveals hidden item
        gameState.getMap().getCurrentRoom().getItemByName("dinner").setHidden(false);
        addAndRemoveItem(gameState, "dinner");
    }

    public static void makeDry(GameState gameState){
        //reveals hidden item
        gameState.getMap().getCurrentRoom().getItemByName("dry").setHidden(false);
        addAndRemoveItem(gameState, "dry");
    }

    public static void makeWet(GameState gameState){
        //reveals hidden item
        gameState.getMap().getCurrentRoom().getItemByName("wet").setHidden(false);
        addAndRemoveItem(gameState, "wet");
    }

    public static void makeBatter(GameState gameState){
        //reveals hidden item
        gameState.getMap().getCurrentRoom().getItemByName("batter").setHidden(false);
        addAndRemoveItem(gameState, "batter");
    }

    public static void addAndRemoveItem(GameState gameState, String itemName){
        // adds to inventory
        Item newitem = gameState.getMap().getCurrentRoom().getItemByName(itemName);
        gameState.getPlayer().getInventory().add(newitem);
        // removes from room
        gameState.getMap().getCurrentRoom().getItems().remove(newitem);
    }

}
