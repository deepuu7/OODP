package week3;

import java.util.ArrayList;

class Competitor12 {}

class ArcheryCompetitor12 extends Competitor12 {
    public void aimTarget() { System.out.println("Archery: Aiming at bullseye."); }
}

class EsportsCompetitor12 extends Competitor12 {
    public void getGamePlayed() { System.out.println("Esports: Playing Valorant."); }
}

class ShootingCompetitor12 extends Competitor12 {
    public void reloadRifle() { System.out.println("Shooting: Reloading rifle."); }
}

public class task12 {
    public static void main(String[] args) {
        ArrayList<Competitor12> list = new ArrayList<>();
        list.add(new ArcheryCompetitor12());
        list.add(new EsportsCompetitor12());
        list.add(new ShootingCompetitor12());

        for (Competitor12 c : list) {
            if (c instanceof ArcheryCompetitor12) {
                ((ArcheryCompetitor12) c).aimTarget();
            } else if (c instanceof EsportsCompetitor12) {
                ((EsportsCompetitor12) c).getGamePlayed();
            } else if (c instanceof ShootingCompetitor12) {
                ((ShootingCompetitor12) c).reloadRifle();
            }
        }
    }
}