package buchverwaltung.persistence;

import buchverwaltung.model.Buch;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/** Liest und schreibt Dateien; zeigt keine Swing-Dialoge und veraendert das Modell nicht. */
public class DateiVerwaltung {
    /** Alle Attribute einschliesslich der IDs ausdruecklich in UTF-8 speichern. */
    public void speichern(Path datei, List<Buch> buecher) throws IOException {
        try (BufferedWriter writer =
            Files.newBufferedWriter(datei, StandardCharsets.UTF_8)) {

        for (Buch buch : buecher) {

            writer.write(
                    buch.getBuchId() + ";" +
                    buch.getTitel() + ";" +
                    buch.getAutor() + ";" +
                    buch.getErscheinungsjahr() + ";" +
                    buch.getSeitenzahl() + ";" +
                    buch.getVerlag() + ";" +
                    buch.getPreis() + ";" +
                    buch.isGelesen()
            );

            writer.newLine();
        }
    }
    }

    /** Dateistruktur vollstaendig lesen und pruefen, bevor die Buecher zurueckgegeben werden.
     * Ungueltiges Dateiformat durch IOException melden. Aktuelle Liste nicht veraendern.
     */
    public List<Buch> laden(Path datei) throws IOException {
        List<Buch> geladeneBuecher = new ArrayList<>();
    Set<Integer> ids = new HashSet<>();

    try (BufferedReader reader =
            Files.newBufferedReader(datei, StandardCharsets.UTF_8)) {

        String zeile;

        while ((zeile = reader.readLine()) != null) {

            String[] daten = zeile.split(";", -1);

            if (daten.length != 8) {
                throw new IOException("Ungültiges Dateiformat.");
            }

            try {
                int buchId = Integer.parseInt(daten[0]);
                String titel = daten[1];
                String autor = daten[2];
                int erscheinungsjahr = Integer.parseInt(daten[3]);
                int seitenzahl = Integer.parseInt(daten[4]);
                String verlag = daten[5];
                double preis = Double.parseDouble(daten[6]);

                if (!daten[7].equals("true") &&
                    !daten[7].equals("false")) {
                    throw new IOException("Ungültiger Gelesen-Status.");
                }

                boolean gelesen = Boolean.parseBoolean(daten[7]);

                if (!ids.add(buchId)) {
                    throw new IOException("Doppelte Buch-ID.");
                }

                Buch buch = new Buch(
                        buchId, titel, autor,
                        erscheinungsjahr, seitenzahl,
                        verlag, preis, gelesen
                );

                geladeneBuecher.add(buch);

            } catch (NumberFormatException e) {
                throw new IOException("Ungültige Zahlenwerte in der Datei.", e);
            }
        }
    }

    return geladeneBuecher;
    }
}
