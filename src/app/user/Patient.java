/*
 * Patient
 * A class for a patient.
 * Last updated: 11/30/2026
 * Authors: Elsius, kcompsci9
 */
package user;

public class Patient extends User{
    private String name;
    private float height;
    private float weight;
    
    public Patient(String username, String password){
        super(username, password);
    }

    /**
     * Sets the name of the patient.
     */
    public void setName(String input){
        this.name = input;
    }

    /**
     * Sets the height of the patient.
     */
    public void setHeight(float height) {
        this.height = height;
    }

    /**
     * Sets the weight of the patient.
     */
    public void setWeight(float weight) {
        this.weight = weight;
    }

    /**
     * Gets the name of the patient.
     * @return The name of the patient.
     */
    public String getName(){
        return this.name;
    }

    /**
     * Gets the height of the patient.
     * @return The height of the patient.
     */
    public float getHeight() {
        return this.height;
    }

    /**
     * Gets the weight of the patient.
     * @return The weight of the patient.
     */
    public float getWeight() {
        return this.weight;
    }

    public void retrievePatientInfo(){
        // get info from backend and set name, height, weight
    }
    
    public void viewAccountInfo(){
        // update the gui with the patient info
        // maybe call retrievePatientInfo if info is still uninitialized
    }
}
