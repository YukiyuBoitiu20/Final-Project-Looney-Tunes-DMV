/**
 * Represents a Citizen with a first and last name.
 * @author David A. Rivera Ortiz
 * @version 1.0
 * @since 2026-05-23
 */
public class Citizen {
    private String firstName;
    private String lastName;
    /**
     * Default constructor setting names to "No Name".
     * 
     */
    public Citizen() {
        firstName = "No Name";
        lastName = "No Name";
    }
    /**
     * Constructor accepting first and last name.
     * 
     * @param inFirst The citizen's first name.
     * @param inLast The citizen's last name.
     * 
     */
    public Citizen(String inFirst, String inLast) {
        firstName = inFirst;
        lastName = inLast;
    }
    /**
     * Sets the first name.
     * 
     * @param inFirst The new first name.
     * 
     */
    public void setFirstName(String inFirst) {
        firstName = inFirst;
    }
    /**
     * Gets the first name.
     * 
     * @return The first name.
     * 
     */
    
    public String getFirstName() {
        return firstName;
    }
    /**
     * Sets the last name.
     * 
     * @param inLast The new last name.
     * 
     */
    public void setLastName(String inLast) {
        lastName = inLast;
    }
    /**
     * Gets the last name.
     * 
     * @return The last name
     * 
     */
    public String getLastName() {
        return lastName;
    }
    /**
     * Returns a string representation of the Citizen.
     * 
     * @return Formatted string with first name, space, and last name.
     * 
     */
    
    public String toString() {
        return firstName + " " + lastName;
    }
}