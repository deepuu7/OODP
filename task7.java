package week3;

class CompetitionRules {
    public final void displayRules() {
        System.out.println("Rule 1: No cheating allowed.");
        System.out.println("Rule 2: Respect all competitors.");
    }
}

class CustomRules extends CompetitionRules {
    /*
     * Attempting to override displayRules() causes a compilation error:
     * "displayRules() in CustomRules cannot override displayRules() in CompetitionRules
     *  overridden method is final"
     *
     * Explanation: Declaring a method as 'final' prevents subclasses from altering its
     * implementation, ensuring core rules remain consistent.
     */
}

class XXXCompetitor7 {
    public final int competitorID;

    public XXXCompetitor7(int competitorID) {
        this.competitorID = competitorID;
    }
}

public class task7 {
    public static void main(String[] args) {
        XXXCompetitor7 c = new XXXCompetitor7(202);
        System.out.println("Competitor ID: " + c.competitorID);

        // Attempting to change final field causes compilation error:
        // c.competitorID = 303; // Error: cannot assign a value to final variable competitorID

        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();
    }
}