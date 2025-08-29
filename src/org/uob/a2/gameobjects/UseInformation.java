package org.uob.a2.gameobjects;

/**
 * Represents information about how an object can be used in the game.
 * 
 * <p>
 * This class stores details about the usage of an object, such as whether it has
 * already been used, the type of action it performs, the target of the action,
 * the result of the action, and any associated message.
 * </p>
 */
public class UseInformation {

    private boolean isUsed;
    private String action;
    private String target;
    private String result;
    private String message;
    

    // Constructs a new UseInformation object with the specified attributes.
    public UseInformation(boolean isUsed, String action, String target, String result, String message){
        this.isUsed = isUsed;
        this.action = action;
        this.target = target;
        this.result = result;
        this.message = message;
    }


    // Checks if the object has already been used.
    public boolean isUsed(){
        return isUsed;
    }


    // Sets whether the object has been used.
    public void setUsed(boolean isUsed){
        this.isUsed = isUsed;
    }


    // Retrieves the type of action associated with this usage.
    public String getAction(){
        return action;
    }


    // Sets the type of action associated with this usage.
    public void setAction(String action){
        this.action = action;
    }


    // Retrieves the key of the game object being targeted.
    public String getTarget(){
        return target;
    }


    // Sets the key of the game object being targeted.
    public void setTarget(String target){
        this.target = target;
    }


    // Retrieves the key of the resulting game object.
    public String getResult(){
        return result;
    }

    
    // Sets the key of the resulting game object.
    public void setResult(String result){
        this.result = result;
    }


    // Retrieves the message associated with this usage.
    public String getMessage(){
        return message;
    }


    // Sets the message associated with this usage.
    public void setMessage(String message){
        this.message = message;
    }


    /**
     * Returns a string representation of the usage information, including all attributes.
     *
     * @return a string describing the usage information
     */
    @Override
    public String toString() {
        return "UseInformation{" +
                "isUsed=" + isUsed +
                ", action='" + action + '\'' +
                ", target='" + target + '\'' +
                ", result='" + result + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
