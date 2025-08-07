package appUFC;

import java.time.LocalDate;

public class MachAmical extends Match{
    public MachAmical(String id, LocalDate date, String endroit, Combattant combattant1, Combattant combattant2) {
        super(id, date, endroit, combattant1, combattant2);
    }

    @Override
    public void terminer() {
        super.terminer();
    }
}
