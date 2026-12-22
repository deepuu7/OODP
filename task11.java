package week3;

class XXXCompetitor11 {
    public double getOverallScore() { return 5.0; }
}

class AdvancedCompetitor11 extends XXXCompetitor11 {
    @Override
    public double getOverallScore() { return 9.6; }
    public void extraTraining() { System.out.println("Performing extra training session!"); }
}

public class task11 {
    public static void main(String[] args) {
        XXXCompetitor11 c = new AdvancedCompetitor11(); // Upcasting
        System.out.println("Score: " + c.getOverallScore());

        // Downcasting back to AdvancedCompetitor
        ((AdvancedCompetitor11) c).extraTraining();
    }
}