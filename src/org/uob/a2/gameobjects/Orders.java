package org.uob.a2.gameobjects;

// Stores all information and methods for orders
public class Orders {
    
    private String orderName;
    private String orderRecipe;
    private String house;
    private boolean complete;

    // Orders contructor
    public Orders(String orderName,String orderRecipe, String house, boolean complete){
        this.orderName = orderName;
        this.orderRecipe = orderRecipe;
        this.house = house;
        this.complete = complete;
    }

    //setters
    // sets complete status of order
    public void setComplete(boolean status){
        this.complete = status;
    }

    //getters
    // returns order name
    public String getOrderName(){
        return orderName;
    }

    // returns order's recpie
    public String getOrderRecpie(){
        return orderRecipe;
    }

    // return id of house deliver address
    public String getHouse(){
        return house;
    }

    // returns complete status of order
    public boolean getComplete(){
        return complete;
    }
}
