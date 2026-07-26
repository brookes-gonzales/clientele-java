package com.brookesgonzales.clientele;

public class SalesAssociate {

    private String firstName;
    private String lastName;
    private final int employeeNumber;
    private boolean isActive;

    public SalesAssociate(String firstName, String lastName, int employeeNumber, boolean isActive){
        this.firstName = firstName;
        this.lastName = lastName;
        this.employeeNumber = employeeNumber;
        this.isActive = isActive;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getEmployeeNumber() {
        return employeeNumber;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    public String getFullName(){
        return firstName + " " + lastName;
    }
}
