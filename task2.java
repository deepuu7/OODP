package week3;

class XXXCompetitor2 {
    private int competitorID;
    private String name;
    private String level;
    private String country;

    public XXXCompetitor2(int competitorID, String name, String level, String country) {
        setCompetitorID(competitorID);
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    public int getCompetitorID() { return competitorID; }

    public void setCompetitorID(int competitorID) {
        if (competitorID < 0) {
            System.out.println("Error: competitorID cannot be negative.");
        } else {
            this.competitorID = competitorID;
        }
    }

    public String getLevel() { return level; }

    public void setLevel(String level) {
        if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
            this.level = level;
        } else {
            System.out.println("Error: Invalid level. Must be Beginner, Intermediate, or Advanced.");
        }
    }

    public void display() {
        System.out.println("ID: " + competitorID + ", Name: " + name + ", Level: " + level + ", Country: " + country);
    }
}

public class task2 {
    public static void main(String[] args) {
        XXXCompetitor2 c = new XXXCompetitor2(101, "Sita", "Beginner", "Nepal");
        c.display();

        // Testing invalid updates
        c.setCompetitorID(-5);
        c.setLevel("Pro");
        c.display(); // Remains unchanged

        // Testing valid update
        c.setLevel("Advanced");
        c.display();
    }
}