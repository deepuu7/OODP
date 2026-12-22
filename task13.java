package week3;

class Competitor13 {
    protected String name;
    public Competitor13(String name) { this.name = name; }
}

class EsportsCompetitor13 extends Competitor13 {
    private String game;
    public EsportsCompetitor13(String name, String game) {
        super(name);
        this.game = game;
    }

    public String getGamePlayed() {
        return game;
    }
}

public class task13 {
    public static void main(String[] args) {
        Competitor13 comp = new EsportsCompetitor13("David", "Counter-Strike 2"); // Upcasting

        if (comp instanceof EsportsCompetitor13) {
            EsportsCompetitor13 esports = (EsportsCompetitor13) comp; // Safe downcasting
            System.out.println("Game Played: " + esports.getGamePlayed());
        } else {
            System.out.println("Not an EsportsCompetitor.");
        }
    }
}