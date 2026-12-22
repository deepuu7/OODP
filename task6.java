package week3;

class XXXCompetitor6 {
    // Simple average
    public double getOverallScore(int[] scores) {
        int sum = 0;
        for (int s : scores) sum += s;
        return (double) sum / scores.length;
    }

    // Weighted average based on level
    public double getOverallScore(int[] scores, String level) {
        double avg = getOverallScore(scores);
        switch (level) {
            case "Beginner": return avg * 0.8;
            case "Intermediate": return avg * 1.0;
            case "Advanced": return avg * 1.2;
            default: return avg;
        }
    }
}

public class task6 {
    public static void main(String[] args) {
        XXXCompetitor6 c = new XXXCompetitor6();
        int[] scores = {8, 9, 7, 10};

        System.out.println("Simple Average: " + c.getOverallScore(scores));
        System.out.println("Weighted Average (Advanced): " + c.getOverallScore(scores, "Advanced"));
    }
}