package model;

import java.sql.Date;

/**
 * Report Model representing a public user's crime report.
 */
public class Report {
    private int id;
    private String name;
    private String location;
    private String description;
    private Date dateSubmitted;
    private String status;

    public Report() {}

    public Report(int id, String name, String location, String description, Date dateSubmitted, String status) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.dateSubmitted = dateSubmitted;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getDateSubmitted() { return dateSubmitted; }
    public void setDateSubmitted(Date dateSubmitted) { this.dateSubmitted = dateSubmitted; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Report from " + name + " at " + location + " Status: " + status;
    }
}
