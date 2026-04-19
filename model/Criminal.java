package model;

/**
 * Criminal Model representing a known criminal element.
 */
public class Criminal {
    private int id;
    private String name;
    private String crimeHistory;
    private int associatedCaseId;

    public Criminal() {}

    public Criminal(int id, String name, String crimeHistory, int associatedCaseId) {
        this.id = id;
        this.name = name;
        this.crimeHistory = crimeHistory;
        this.associatedCaseId = associatedCaseId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCrimeHistory() { return crimeHistory; }
    public void setCrimeHistory(String crimeHistory) { this.crimeHistory = crimeHistory; }

    public int getAssociatedCaseId() { return associatedCaseId; }
    public void setAssociatedCaseId(int associatedCaseId) { this.associatedCaseId = associatedCaseId; }

    @Override
    public String toString() {
        return name + " (History: " + crimeHistory + ")";
    }
}
