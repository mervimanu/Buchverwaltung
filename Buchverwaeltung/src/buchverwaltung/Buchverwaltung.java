package buchverwaltung;
import buchverwaltung.controller.BuchController;
import buchverwaltung.model.BuchlistenModell;
import buchverwaltung.model.BuchValidierung;
import buchverwaltung.persistence.DateiVerwaltung;
import buchverwaltung.view.Hauptfenster;
import java.awt.EventQueue; 

/**
 * Programmeinstieg: Erstellt und verbindet
 * die Komponenten der Buchverwaltung.
 */

public class Buchverwaltung {
    public static void main(String[] args) {
         EventQueue.invokeLater(() -> {

            BuchlistenModell modell = new BuchlistenModell();

            Hauptfenster ansicht = new Hauptfenster();

            DateiVerwaltung dateiVerwaltung = new DateiVerwaltung();

            BuchValidierung validierung = new BuchValidierung();

            BuchController controller = new BuchController(
                    modell, ansicht, dateiVerwaltung, validierung);

            controller.starten();
        });
    }
}
