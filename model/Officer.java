package model;

/**
 * Officer Model representing a police officer in the system.
 */
public class Officer {
    private int id;
    private String name;
    private String rankTitle;
    private int assignedCases;
    private int solvedCases;
    private double performanceScore;

    public Officer() {}

    public Officer(int id, String name, String rankTitle, int assignedCases, int solvedCases, double performanceScore) {
        this.id = id;
        this.name = name;
        this.rankTitle = rankTitle;
        this.assignedCases = assignedCases;
        this.solvedCases = solvedCases;
        this.performanceScore = performanceScore;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRankTitle() { return rankTitle; }
    public void setRankTitle(String rankTitle) { this.rankTitle = rankTitle; }

    public int getAssignedCases() { return assignedCases; }
    public void setAssignedCases(int assignedCases) { this.assignedCases = assignedCases; }

    public int getSolvedCases() { return solvedCases; }
    public void setSolvedCases(int solvedCases) { this.solvedCases = solvedCases; }

    public double getPerformanceScore() { return performanceScore; }
    public void setPerformanceScore(double performanceScore) { this.performanceScore = performanceScore; }

    @Override
    public String toString() {
        return rankTitle + " " + name + " (ID: " + id + ")";
    }
}
