package week3;

import java.util.ArrayList;

class Competitor10 {
    protected String name;
    public Competitor10(String name) { this.name = name; }
    public String getFullDetails() { return "Competitor: " + name; }
}

class ArcheryCompetitor10 extends Competitor10 {
    public ArcheryCompetitor10(String name) { super(name); }
    @Override
    public String getFullDetails() { return "Archery Competitor: " + name; }
}

class EsportsCompetitor10 extends Competitor10 {
    public EsportsCompetitor10(String name) { super(name); }
    @Override
    public String getFullDetails() { return "Esports Competitor: " + name; }
}

class ShootingCompetitor10 extends Competitor10 {
    public ShootingCompetitor10(String name) { super(name); }
    @Override
    public String getFullDetails() { return "Shooting Competitor: " + name; }
}

public class task10 {
    public static void main(String[] args) {
        ArrayList<Competitor10> list = new ArrayList<>();
        list.add(new ArcheryCompetitor10("Alice"));
        list.add(new EsportsCompetitor10("Bob"));
        list.add(new ShootingCompetitor10("Charlie"));

        for (Competitor10 c : list) {
            System.out.println(c.getFullDetails());
        }
    }
}