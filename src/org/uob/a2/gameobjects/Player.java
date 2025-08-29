package org.uob.a2.gameobjects;

import java.util.ArrayList;

/**
 * Represents the player in the game, including their name, inventory, and equipment.
 * 
 * <p>
 * The player can carry items and equipment, interact with the game world, and perform
 * actions using their inventory or equipment.
 * </p>
 */
public class Player {
    
    private String name;
    private ArrayList<Item> inventory;
    private ArrayList<Equipment> equipment;
   
    // Default constructor for Player.
    public Player(){};

    // Constructs a new Player with the specified name and initializes their inventory and equipment.
    public Player(String name){
        this.name = name;
        this.inventory = new ArrayList<>();
        this.equipment = new ArrayList<>();
    }


    // Retrieves the name of the player.
    public String getName(){
        return name;
    }


    // Retrieves the player's inventory.
    public ArrayList<Item> getInventory(){
        return inventory;
    }


    // Checks if the player has an item with the specified name in their inventory.
    public boolean hasItem(String itemName){

        for(Item i: this.inventory){
            if((i.name).equals(itemName)){
                return true;
            }
        }
        return false;
    }


    // Retrieves an item from the player's inventory by its name.
    public Item getItem(String itemName){

        for(Item i: this.inventory){
            if((i.name).equals(itemName)){
                return i;
            }
        }
        return null; 
    }


    // Adds an item to the player's inventory.
    public void addItem(Item item){
        inventory.add(item);
    }


    // Retrieves the player's equipment.
    public ArrayList<Equipment> getEquipment(){
        return equipment;
    }


    // Checks if the player has equipment with the specified name.
    public boolean hasEquipment(String equipmentName){
        for(Equipment e: this.equipment){
            if((e.name).equals(equipmentName)){
                return true;
            }
        }
        return false;
    }


    // Retrieves a piece of equipment by its name.
    public Equipment getEquipment(String equipmentName){

        for(Equipment e: this.equipment){
            if((e.name).equals(equipmentName)){
                return e;
            }
        }
        return null; 
    }


    // Adds a piece of equipment to the player's collection.
    public void addEquipment(Equipment equipment){
        this.equipment.add(equipment);
    }



    /**
     * Returns a string representation of the player's current state, including their name,
     * inventory, and equipment descriptions.
     *
     * @return a string describing the player, their inventory, and equipment
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("Player Name: " + this.name + "\nInventory:\n");
        for (Item i : this.inventory) {
            out.append("- ").append(i.getDescription()).append("\n");
        }
        out.append("Equipment:\n");
        for (Equipment e : this.equipment) {
            out.append("- ").append(e.getDescription()).append("\n");
        }
        return out.toString();
    }
}
