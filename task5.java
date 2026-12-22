package week3;

class XXXCompetitor5 {
    public double getOverallScore() {
        return 5.0;
    }
}

class AdvancedCompetitor5 extends XXXCompetitor5 {
    @Override
    public double getOverallScore() {
        return 9.8;
    }
}

public class task5 {
    public static void main(String[] args) {
        XXXCompetitor5 c = new AdvancedCompetitor5();
        System.out.println("Overall Score: " + c.getOverallScore()); // Calls subclass version (9.8)
    }
}