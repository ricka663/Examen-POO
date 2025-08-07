package appUFC;

import java.time.LocalDate;

public class MatchTitre extends Match{
    public MatchTitre(String id, LocalDate date, String endroit, Combattant combattant1, Combattant combattant2) {
        super(id, date, endroit, combattant1, combattant2);
    }

    @Override
    public void terminer() {
        if (point1 > point2) {
            combattant1.vicoire();
            combattant2.defaite();
            combattant1.ajouterTitre();
        }
    }
}
