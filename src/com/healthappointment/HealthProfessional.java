package com.healthappointment;

public class HealthProfessional {
    // Instance variables: ID (only digits), name, general related attributes (work location)
    private int id; // Store only digits as required
    private String name;
    private String workLocation; // General attribute: work location (applicable to all health professionals)

    // 1. Default constructor (required by the assignment to be retained, eliminate the "unused" risk through initialization logic)
    public HealthProfessional() {
        // Call setters to assign default values to attributes, while triggering the use of setters
        setId(0); // Call setId()
        setName("Unknown Professional"); // Call setName()
        setWorkLocation("Unspecified Location"); // Call setWorkLocation()
        System.out.println("Default HealthProfessional created (ID: " + getId() + ", Name: " + getName() + ")");
    }

    // 2. All-arguments constructor (initialize all instance variables, required by the assignment)
    public HealthProfessional(int id, String name, String workLocation) {
        // Call setters to implement data validation, while triggering the use of setters
        setId(id);
        setName(name);
        setWorkLocation(workLocation);
    }

    // 3. Method to print all instance variables (required by the assignment, call getters to eliminate warnings)
    public void printDetails() {
        System.out.println("=== Health Professional Details ===");
        System.out.println("ID: " + getId()); // Call getId()
        System.out.println("Name: " + getName()); // Call getName()
        System.out.println("Work Location: " + getWorkLocation()); // Call getWorkLocation()
        System.out.println();
    }

    // Getters (called by printDetails() to eliminate unused warnings)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getWorkLocation() {
        return workLocation;
    }

    // Setters (called by constructors to eliminate unused warnings, while adding data validation)
    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        } else {
            System.out.println("Warning: ID must be positive. Setting default ID: 0");
            this.id = 0;
        }
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Warning: Name cannot be empty. Setting default name: 'Unknown Professional'");
            this.name = "Unknown Professional";
        }
    }

    public void setWorkLocation(String workLocation) {
        if (workLocation != null && !workLocation.isEmpty()) {
            this.workLocation = workLocation;
        } else {
            System.out.println("Warning: Work location cannot be empty. Setting default: 'Unspecified Location'");
            this.workLocation = "Unspecified Location";
        }
    }
}