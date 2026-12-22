package week3;

class Name1 {
    private String firstName;
    private String lastName;

    public Name1(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}

class XXXCompetitor1 {
    private int competitorID;
    private Name1 name;
    private String level;
    private String country;

    public XXXCompetitor1(int competitorID, Name1 name, String level, String country) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
    }

    // Getters and Setters
    public int getCompetitorID() { return competitorID; }
    public void setCompetitorID(int competitorID) { this.competitorID = competitorID; }

    public Name1 getName() { return name; }
    public void setName(Name1 name) { this.name = name; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public double getOverallScore() {
        return 8.5; // Default placeholder score
    }
}

public class task1 {
    public static void main(String[] args) {
        Name1 name = new Name1("Aarav", "Sharma");
        XXXCompetitor1 c1 = new XXXCompetitor1(101, name, "Beginner", "Nepal");

        System.out.println("Initial Country: " + c1.getCountry());
        c1.setCountry("India"); // Updating allowed field
        c1.setLevel("Intermediate");

        System.out.println("Competitor: " + c1.getName().getFullName());
        System.out.println("Updated Country: " + c1.getCountry());
        System.out.println("Updated Level: " + c1.getLevel());
        System.out.println("Overall Score: " + c1.getOverallScore());
    }
}