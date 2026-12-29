package buchverwaltung.model;

/** Fachliche Regeln: Titel erforderlich, sinnvolle Zahlen, endlicher und nicht negativer Preis. */
public class BuchValidierung {
    /** Bei ungueltigen Daten eine IllegalArgumentException mit verstaendlicher Meldung ausloesen. */
   
public void pruefen(Buch buch) throws IllegalArgumentException {

    if (buch == null) {
        throw new IllegalArgumentException("Das Buch darf nicht null sein.");
    }

    if (buch.getTitel() == null || buch.getTitel().trim().isEmpty()) {
        throw new IllegalArgumentException("Der Titel darf nicht leer sein.");
    }

    if (buch.getErscheinungsjahr() <= 0) {
        throw new IllegalArgumentException("Das Erscheinungsjahr muss positiv sein.");
    }

    if (buch.getSeitenzahl() <= 0) {
        throw new IllegalArgumentException("Die Seitenzahl muss positiv sein.");
    }

    if (!Double.isFinite(buch.getPreis()) || buch.getPreis() < 0) {
        throw new IllegalArgumentException("Der Preis muss endlich und nicht negativ sein.");
    }
}
}   
    

