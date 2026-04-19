package model;

import java.sql.Date;

/**
 * Case Model representing a crime case.
 * Demonstrates Classes, Objects, Methods and Constructors for real-world entities.
 */
public class Case implements Comparable<Case> {
    private int id;
    private String crimeType;
    private String location;
    private Date dateReported;
    private String status;
    private int priority; // 1-10, 10 being highest
    private int assignedOfficerId;
    private String description;

    // Constructors (Overloading demonstrated)
    public Case() {}

    public Case(int id, String crimeType, String location, Date dateReported, String status, int priority, int assignedOfficerId, String description) {
        this.id = id;
        this.crimeType = crimeType;
        this.location = location;
        this.dateReported = dateReported;
        this.status = status;
        this.priority = priority;
        this.assignedOfficerId = assignedOfficerId;
        this.description = description;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCrimeType() { return crimeType; }
    public void setCrimeType(String crimeType) { this.crimeType = crimeType; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Date getDateReported() { return dateReported; }
    public void setDateReported(Date dateReported) { this.dateReported = dateReported; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public int getAssignedOfficerId() { return assignedOfficerId; }
    public void setAssignedOfficerId(int assignedOfficerId) { this.assignedOfficerId = assignedOfficerId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // Overriding the compareTo method to sort by Priority (highest first)
    @Override
    public int compareTo(Case other) {
        return Integer.compare(other.priority, this.priority);
    }
    
    // Method Overriding
    @Override
    public String toString() {
        return "Case #" + id + " - " + crimeType + " (" + status + ") Priority: " + priority;
    }
}
