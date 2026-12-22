package week3;

class Competitor14 {}

class ArcheryCompetitor14 extends Competitor14 {}

class EsportsCompetitor14 extends Competitor14 {
    public String getGamePlayed() { return "Dota 2"; }
}

public class task14 {
    public static void main(String[] args) {
        Competitor14 comp = new ArcheryCompetitor14(); // Actually refers to ArcheryCompetitor

        try {
            // Attempting invalid downcast to EsportsCompetitor
            EsportsCompetitor14 esports = (EsportsCompetitor14) comp;
            System.out.println(esports.getGamePlayed());
        } catch (ClassCastException e) {
            System.out.println("Caught ClassCastException: Cannot cast ArcheryCompetitor to EsportsCompetitor!");
            System.out.println("Details: " + e.getMessage());
        }
    }
}