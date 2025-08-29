package org.uob.a2.gameobjects;

import java.util.ArrayList;

/**
 * Represents a room in the game, which is a type of {@code GameObject}.
 * 
 * <p>
 * Rooms can have items, equipment, features, and exits. They also manage navigation
 * and interactions within the game world.
 * </p>
 */
public class Room extends GameObject {

    private ArrayList<Item> items;
    private ArrayList<Equipment> equipment;
    private ArrayList<Feature> features;
    private ArrayList<Exit> exits;
    

    // Default constructor for Room.
    public Room(){}


    // Constructs a new Room with the specified attributes.
    public Room(String id, String name, String description, boolean hidden){
        super(id, name, description, hidden);
        items = new ArrayList<>();
        equipment = new ArrayList<>();
        features = new ArrayList<>();
        exits = new ArrayList<>();

    }

    // Sets the name of the room.
    @Override
    public void setName(String name){
        this.name = name;
    }


    // Sets the description of the room.
    @Override
    public void setDescription(String description){
        this.description = description;
    }


    // Retrieves the name of the room.
    @Override
    public String getName(){
        return name;
    }


    // Retrieves the description of the room.
    @Override
    public String getDescription(){
        return description;
    }


    // Retrieves the exits of the room.
    public ArrayList<Exit> getExits(){
        return exits;
    }


    // Adds an exit to the room.
    public void addExit(Exit exit){
        exits.add(exit);
    }


    // Retrieves the items in the room.
    public ArrayList<Item> getItems(){
        return items;
    }


    // Retrieves an item by its ID.
    public Item getItem(String id){

        for(Item i: this.items){
            if(i.getId().equals(id)){
                return i;
            }
        }
        return null; 
    }


    // Retrieves an item by its name.
    public Item getItemByName(String name){
        for(Item i: this.items){
            if((i.name).equals(name)){
                return i;
            }
        }
        return null; 
    }


    // Retrieves a feature by its name.
    public Feature getFeatureByName(String name){
        for(Feature f: this.features){
            if((f.name).equals(name)){
                return f;
            }
        }
        return null; 
    } 


    // Retrieves the equipment in the room.
    public ArrayList<Equipment> getEquipments(){
        return equipment;
    }


    // Retrieves equipment by its name.
    public Equipment getEquipmentByName(String name){
        for(Equipment e: this.equipment){
            if((e.name).equals(name)){
                return e;
            }
        }
        return null; 
    }


    // Retrieves an exit by its ID.
    public Exit getExit(String id){
        for(Exit e: this.exits){
            if((e.getId()).equals(id)){
                return e;
            }
        }
        return null;
    }


    // Adds equipment to the room.
    public void addEquipment(Equipment equipment){
        this.equipment.add(equipment);
    }


    // Retrieves a feature by its id.
    public Feature getFeature(String id){

        for(Feature f: this.features){
            if((f.getId()).equals(id)){
                return f;
            }
        }
        return null;
    }


    // Adds an item to the room.
    public void addItem(Item item){
        items.add(item);
    }


    // Retrieves the features in the room.
    public ArrayList<Feature> getFeatures(){
        return features;
    }


    // Retrieves all game objects in the room.
    public ArrayList<GameObject> getAll(){
        ArrayList<GameObject> gameObjects = new ArrayList<>();
        gameObjects.addAll(items);
        gameObjects.addAll(equipment);
        gameObjects.addAll(features);
        gameObjects.addAll(exits);
        return gameObjects;
    }


    // Adds a feature to the room.
    public void addFeature(Feature feature){
        features.add(feature);
    }


    // Checks if the room contains an item with the specified name.
    public boolean hasItem(String itemName){
        for(Item i: this.items){
            if((i.getName()).equals(itemName)){
                return true;
            }
        }
        return false;
    }


    // Checks if the room contains equipment with the specified name.
    public boolean hasEquipment(String name){
        for(Equipment e: this.equipment){
            if((e.getName()).equals(name)){
                return true;
            }
        }
        return false;
    }



    /**
     * Returns a string representation of the room, including its contents and description.
     *
     * @return a string describing the room
     */
    @Override
    public String toString() {
        String out = "[" + id + "] Room: " + name + "\nDescription: " + description + "\nIn the room there is: ";
        for (Item i : this.items) {
            out += i + "\n";
        }
        for (Equipment e : this.equipment) {
            out += e + "\n";
        }
        for (Feature f : this.features) {
            out += f + "\n";
        }
        for (Exit e : this.exits) {
            out += e + "\n";
        }
        return out + "\n";
    }
}
