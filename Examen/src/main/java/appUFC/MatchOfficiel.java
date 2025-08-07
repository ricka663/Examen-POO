package appUFC;

import java.time.LocalDate;

public class MatchOfficiel extends Match{
    public MatchOfficiel(String id, LocalDate date, String endroit, Combattant combattant1, Combattant combattant2) {
        super(id, date, endroit, combattant1, combattant2);
    }

    @Override
    public void terminer() {
        if (point1 > point2) {
            combattant1.vicoire();
        } else if (point2 > point1) {
            combattant2.vicoire();
            combattant1.defaite();
        } else  {
            combattant1.egalite();
            combattant2.egalite();
        }
    }
}