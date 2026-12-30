package buchverwaltung.controller;

import buchverwaltung.model.BuchlistenModell;
import buchverwaltung.model.BuchValidierung;
import buchverwaltung.persistence.DateiVerwaltung;
import buchverwaltung.view.Hauptfenster;
import buchverwaltung.model.Buch;
import java.util.Optional;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Koordiniert Benutzeraktionen; enthaelt keine Swing-Komponenten und kein
 * Dateiformat.
 */
public class BuchController {

    private final BuchlistenModell modell;
    private final Hauptfenster ansicht;
    private final DateiVerwaltung dateiVerwaltung;
    private final BuchValidierung validierung;
    private String aktuellerSuchbegriff = "";
    // Merkt, ob ungespeicherte Änderungen vorhanden sind
private boolean ungespeicherteAenderungen = false;

    public BuchController(BuchlistenModell modell, Hauptfenster ansicht,
            DateiVerwaltung dateiVerwaltung, BuchValidierung validierung) {
        this.modell = modell;
        this.ansicht = ansicht;
        this.dateiVerwaltung = dateiVerwaltung;
        this.validierung = validierung;
    }

    public void starten() {
        ansicht.controllerVerbinden(this);
        listeAktualisieren();
        ansicht.setVisible(true);
    }

   public void listeAktualisieren() {

    List<Buch> buecher = new ArrayList<>(
            modell.buecherSuchen(aktuellerSuchbegriff));
    // Bücher nach Lesestatus filtern
switch (ansicht.getFilterKriterium()) {

    case "Gelesen":
        buecher.removeIf(buch -> !buch.isGelesen());
        break;

    case "Ungelesen":
        buecher.removeIf(buch -> buch.isGelesen());
        break;
}

    switch (ansicht.getSortierKriterium()) {

        case "Titel (A-Z)":
            buecher.sort(Comparator.comparing(
                    Buch::getTitel,
                    String.CASE_INSENSITIVE_ORDER));
            break;

        case "Autor (A-Z)":
            buecher.sort(Comparator.comparing(
                    Buch::getAutor,
                    String.CASE_INSENSITIVE_ORDER));
            break;

        case "Erscheinungsjahr":
            buecher.sort(Comparator.comparingInt(
                    Buch::getErscheinungsjahr));
            break;

        case "Preis":
            buecher.sort(Comparator.comparingDouble(
                    Buch::getPreis));
            break;
    }

    ansicht.buecherAnzeigen(buecher);
    statistikBerechnen();
}
    /** Bücher nach Titel oder Autor suchen. */
public void buecherSuchen(String suchbegriff) {
     aktuellerSuchbegriff = suchbegriff;
    listeAktualisieren();
}



    public void auswahlGeaendert() {
        Optional<Buch> auswahl = ansicht.ausgewaehltesBuch();
        if (auswahl.isPresent()) {
            ansicht.buchImFormularAnzeigen(auswahl.get());
        } else {
            ansicht.formularLeeren();
        }
    }

    /**
     * Formular auslesen, ID vergeben, Daten pruefen, Buch hinzufuegen und
     * Ansicht aktualisieren.
     */
    public void buchHinzufuegen() {
        try {
            int buchId = modell.naechsteBuchId();

            Buch buch = ansicht.eingabenLesen(buchId);

            validierung.pruefen(buch);

            modell.buchHinzufuegen(buch);
            ungespeicherteAenderungen = true;

            listeAktualisieren();

            ansicht.formularLeeren();
            ansicht.erfolgAnzeigen("Das Buch wurde erfolgreich hinzugefügt.");

        } catch (IllegalArgumentException e) {
            ansicht.fehlerAnzeigen(e.getMessage());
        }
    }

    /**
     * Auswahl pruefen, ID beibehalten, Eingaben validieren und Buch aendern.
     */
    public void buchAendern() {
        try {
            Optional<Buch> auswahl = ansicht.ausgewaehltesBuch();

            if (auswahl.isEmpty()) {
                ansicht.fehlerAnzeigen("Bitte wählen Sie ein Buch aus.");
                return;
            }

            int buchId = auswahl.get().getBuchId();

            Buch neueDaten = ansicht.eingabenLesen(buchId);

            validierung.pruefen(neueDaten);

            modell.buchAendern(buchId, neueDaten);
            ungespeicherteAenderungen = true;

            listeAktualisieren();

            ansicht.formularLeeren();
            ansicht.erfolgAnzeigen("Das Buch wurde erfolgreich bearbeitet.");

        } catch (IllegalArgumentException e) {
            ansicht.fehlerAnzeigen(e.getMessage());
        }
    }

    public void buchEntfernen() {
        try {
            Optional<Buch> auswahl = ansicht.ausgewaehltesBuch();

            if (auswahl.isEmpty()) {
                ansicht.fehlerAnzeigen("Bitte wählen Sie ein Buch aus.");
                return;
            }
            if (!ansicht.loeschenBestaetigen(auswahl.get().getTitel())) {
    return;
}
            int buchId = auswahl.get().getBuchId();

            modell.buchEntfernen(buchId);
            ungespeicherteAenderungen = true;

            listeAktualisieren();

            ansicht.formularLeeren();
            ansicht.erfolgAnzeigen("Das Buch wurde erfolgreich gelöscht.");

        } catch (IllegalArgumentException e) {
            ansicht.fehlerAnzeigen(e.getMessage());
        }
    }

    /**
     * Datei auswaehlen, Abbruch behandeln und IOException als Fehlermeldung
     * anzeigen.
     */
    public void speichern() {
        Optional<Path> datei = ansicht.dateiZumSpeichernWaehlen();

        if (datei.isEmpty()) {
            return;
        }

        try {
            dateiVerwaltung.speichern(datei.get(), modell.getBuecher());
            ungespeicherteAenderungen = false;
          ansicht.erfolgAnzeigen("Die Bücher wurden erfolgreich gespeichert."); 
        } catch (IOException e) {
            ansicht.fehlerAnzeigen(e.getMessage());
        }
    }

    /**
     * Alle Buecher laden und pruefen, bevor die Sammlung ersetzt wird. Bei
     * Fehlern oder Abbruch bleibt die aktuelle Sammlung erhalten.
     */
    public void laden() {
        // Ungespeicherte Änderungen vor dem Laden prüfen
if (ungespeicherteAenderungen) {
    if (!ansicht.ladenBestaetigen()) {
        return;
    }
}
        Optional<Path> datei = ansicht.dateiZumLadenWaehlen();

        if (datei.isEmpty()) {
            return;
        }

        try {
            List<Buch> geladeneBuecher
                    = dateiVerwaltung.laden(datei.get());

            for (Buch buch : geladeneBuecher) {
                validierung.pruefen(buch);
            }

            modell.buecherErsetzen(geladeneBuecher);
            ungespeicherteAenderungen = false;

            listeAktualisieren();

            ansicht.formularLeeren();
            ansicht.erfolgAnzeigen("Die Bücher wurden erfolgreich geladen.");

        } catch (IOException | IllegalArgumentException e) {
            ansicht.fehlerAnzeigen(e.getMessage());
        }
    }
    /** Berechnet die Statistik der gesamten Büchersammlung. */
private void statistikBerechnen() {

    List<Buch> alleBuecher = modell.getBuecher();

    int gesamt = alleBuecher.size();
    int gelesen = 0;

    for (Buch buch : alleBuecher) {
        if (buch.isGelesen()) {
            gelesen++;
        }
    }

    ansicht.statistikAktualisieren(gesamt, gelesen);
}
/** Prüft ungespeicherte Änderungen vor dem Schließen. */
public void anwendungSchliessen() {

    if (ungespeicherteAenderungen) {

        if (!ansicht.schliessenBestaetigen()) {
            return;
        }
    }

    ansicht.dispose();
}
}
