package org.uob.a2.gameobjects;

/**
 * Represents an interface for objects that can be used within the game.
 * 
 * <p>
 * Objects implementing this interface must define methods to manage their use
 * information and provide their name.
 * </p>
 */

public interface Usable {

    // Retrieves the name of the object.
    public String getName();

    // Retrieves the use information for the object.
    public UseInformation getUseInformation();

    // Sets the use information for the object.
    public void setUseInformation(UseInformation useInfo);

}
