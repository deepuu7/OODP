package week3;

class XXXCompetitor4 {
    protected double baseScore;

    public XXXCompetitor4(double baseScore) {
        this.baseScore = baseScore;
    }

    public double getOverallScore() {
        return baseScore;
    }
}

class BeginnerCompetitor4 extends XXXCompetitor4 {
    public BeginnerCompetitor4(double baseScore) { super(baseScore); }
    @Override
    public double getOverallScore() { return baseScore * 0.8; }
}

class IntermediateCompetitor4 extends XXXCompetitor4 {
    public IntermediateCompetitor4(double baseScore) { super(baseScore); }
    @Override
    public double getOverallScore() { return baseScore * 1.0; }
}

class AdvancedCompetitor4 extends XXXCompetitor4 {
    public AdvancedCompetitor4(double baseScore) { super(baseScore); }
    @Override
    public double getOverallScore() { return baseScore * 1.2; }
}

public class task4 {
    public static void main(String[] args) {
        BeginnerCompetitor4 b = new BeginnerCompetitor4(10);
        IntermediateCompetitor4 i = new IntermediateCompetitor4(10);
        AdvancedCompetitor4 a = new AdvancedCompetitor4(10);

        System.out.println("Beginner Score: " + b.getOverallScore());
        System.out.println("Intermediate Score: " + i.getOverallScore());
        System.out.println("Advanced Score: " + a.getOverallScore());
    }
}