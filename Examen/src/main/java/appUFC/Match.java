package appUFC;

import java.time.LocalDate;

public class Match {
    protected String id;
    protected LocalDate date;
    protected String endroit;
    protected Combattant combattant1;
    protected Combattant combattant2;
    protected int point1;
    protected int point2;

    public Match(String id, LocalDate date, String endroit, Combattant combattant1, Combattant combattant2) {
        this.id = id;
        this.date = date;
        this.endroit = endroit;
        this.combattant1 = combattant1;
        this.combattant2 = combattant2;
    }

    public void setpoints(int p1, int p2) {
        this.point1 = p1;
        this.point2 = p2;
    }

    public void terminer(){
        System.out.println("Match amical terminé");
    }
}

