package org.uob.a2.gameobjects;

public class Equipment extends GameObject implements Usable {

    // the information about how the equipment is used
    protected UseInformation useInformation;

    // Creates a new Equipment object with the specified attributes.
    public Equipment(String id, String name, String description, boolean hidden, UseInformation useInformation){
        super(id, name, description, hidden);
        this.useInformation = useInformation;
    }


    // Sets the use information for this equipment.
    public void setUseInformation(UseInformation useInformation){
        this.useInformation = useInformation;
    }


    // Retrieves the use information for this equipment.
    public UseInformation getUseInformation(){
        return this.useInformation;
    }


    // Uses this equipment on the specified target, performing actions such as revealing or opening objects.
    public String use(GameObject target, GameState gameState){
        for(int i=0; i<gameState.getMap().getCurrentRoom().getItems().size(); i++){
            if(gameState.getMap().getCurrentRoom().getItems().get(i).getHidden()){
                // hidden object revealed once equipment used
                gameState.getMap().getCurrentRoom().getItems().get(i).setHidden(false);
            }
        }
        
        return useInformation.getMessage();
    }


    /**
     * Returns a string representation of this equipment, including the attributes inherited from {@code GameObject}
     * and the associated use information.
     *
     * @return a string describing the equipment
     */
    @Override
    public String toString() {
        return super.toString() + ", useInformation=" + useInformation;
    }
}
