package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;
import java.util.Random;

public class Deliver extends Command {

    // Creates a new Deliver command for the specified item.
    public Deliver(String item){
        this.value = item;
        commandType = CommandType.DELIVER;
    }


    // Returns a string representation of the cook command, including its type and the target item.
    @Override
    public String toString(){
        return commandType+" "+value; 
    }


    // Executes the cook command.
    public String execute(GameState gameState){
        // checks if use has meal they eant to deliver
        boolean hasItem = gameState.getPlayer().hasItem(value);
        if (hasItem==true) {

            for(Orders o: gameState.getOrders()){
                
                // checks if current order's meal is the meal user is to deliver
                if( (o.getOrderName()).equalsIgnoreCase(value) ){

                    // checks if use is at correct house
                    if( o.getHouse().equals(gameState.getMap().getCurrentRoom().getId()) ){
                        // remove meal from inventory
                        Item removeItem = gameState.getPlayer().getItem(o.getOrderName());
                        gameState.getPlayer().getInventory().remove(removeItem); 
    
                        // order is complete
                        o.setComplete(true);
                        
                        // updates score based on random rating given
                        String rating = mealRating(gameState);
                        
                        // updates score
                        gameState.updateScore(10);

                        // display message
                        return "Rating: "+rating+"/10"+"\n"
                        +"+"+rating+" points : Rating Score \n"
                        +"+10 points : Deliverd meal\n\n"
                        +value+" was delivered to "+gameState.getMap().getCurrentRoom().getDescription();
                    }
                    else{
                        // decreases score by 10
                        gameState.updateScore(-10);
                        System.out.println("-10 points : Delivered to incorect house");

                        return "Not at the right house";
                    }
                }
            }
            return value+" is not a valid order";
        } 
        else {
            return "You dont have that meal in your inventory";
        }
    }

    public static String mealRating(GameState gameState){
        // generates random rating score 0-10
        Random generator = new Random();
        int rating = generator.nextInt(11);

        // rating added to total score
        gameState.updateScore(rating);

        String ratingStr = String.valueOf(rating);
        return ratingStr;
    }
}
