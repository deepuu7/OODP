package week3;

class XXXCompetitor8 {
    public double getOverallScore() { return 5.0; }
}

class AdvancedCompetitor8 extends XXXCompetitor8 {
    @Override
    public double getOverallScore() { return 9.5; }
    public void extraTraining() { System.out.println("Doing extra advanced training."); }
}

public class task8 {
    public static void main(String[] args) {
        XXXCompetitor8 c = new AdvancedCompetitor8(); // Upcasting
        System.out.println("Score: " + c.getOverallScore()); // Calls AdvancedCompetitor version

        // c.extraTraining(); // Compilation Error!

        /*
         * Explanation:
         * The compiler checks method availability based on the REFERENCE type (XXXCompetitor8),
         * not the actual OBJECT type (AdvancedCompetitor8). Because extraTraining() is not
         * declared in XXXCompetitor8, the reference 'c' cannot access it directly without downcasting.
         */
    }
}