package week3;

class Competitor9 {
    public double getOverallScore() { return 6.0; }
}

class ArcheryCompetitor9 extends Competitor9 {
    @Override
    public double getOverallScore() { return 9.2; }

    public void checkBowTension() {
        System.out.println("Checking bow tension...");
    }
}

public class task9 {
    public static void main(String[] args) {
        Competitor9 comp = new ArcheryCompetitor9(); // Upcast reference
        System.out.println("Overall Score: " + comp.getOverallScore()); // Works (9.2)

        // comp.checkBowTension(); 
        // Result: Compilation Error! The symbol checkBowTension() cannot be found in class Competitor9.
    }
}