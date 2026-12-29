package buchverwaltung.view;
// test
import buchverwaltung.model.Buch;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.GridLayout;
/** Wiederverwendbares Formular zum Hinzufuegen und Bearbeiten eines Buches. */
public class BuchFormular extends JPanel {
    private JTextField titelFeld;
    private JTextField autorFeld;
    private JTextField erscheinungsjahrFeld;
    private JTextField seitenzahlFeld;
    private JTextField verlagFeld;
    private JTextField preisFeld;
    private JCheckBox gelesenFeld;

    public BuchFormular() {
    setLayout(new GridLayout(7, 2, 10, 10));

    titelFeld = new JTextField();
    autorFeld = new JTextField();
    erscheinungsjahrFeld = new JTextField();
    seitenzahlFeld = new JTextField();
    verlagFeld = new JTextField();
    preisFeld = new JTextField();
    gelesenFeld = new JCheckBox();

    add(new JLabel("Titel:"));
    add(titelFeld);

    add(new JLabel("Autor:"));
    add(autorFeld);

    add(new JLabel("Erscheinungsjahr:"));
    add(erscheinungsjahrFeld);

    add(new JLabel("Seitenzahl:"));
    add(seitenzahlFeld);

    add(new JLabel("Verlag:"));
    add(verlagFeld);

    add(new JLabel("Preis:"));
    add(preisFeld);

    add(new JLabel("Gelesen:"));
    add(gelesenFeld);
}

    

    /** Eingaben umwandeln; ungueltige Zahlen durch IllegalArgumentException melden.
     * Die ID wird vom Controller vorgegeben und nicht vom Benutzer eingegeben.
     */
   
public Buch eingabenLesen(int buchId)
        throws IllegalArgumentException {

    try {
        String titel = titelFeld.getText().trim();
        String autor = autorFeld.getText().trim();

        int erscheinungsjahr =
                Integer.parseInt(erscheinungsjahrFeld.getText().trim());

        int seitenzahl =
                Integer.parseInt(seitenzahlFeld.getText().trim());

        String verlag = verlagFeld.getText().trim();

        double preis =
                Double.parseDouble(preisFeld.getText().trim().replace(',', '.'));

        boolean gelesen = gelesenFeld.isSelected();

        return new Buch(buchId, titel, autor,
                erscheinungsjahr, seitenzahl,
                verlag, preis, gelesen);

    } catch (NumberFormatException e) {
        throw new IllegalArgumentException(
                "Bitte geben Sie gültige Zahlen ein.");
    }
}

   

public void buchAnzeigen(Buch buch) {

    titelFeld.setText(buch.getTitel());
    autorFeld.setText(buch.getAutor());

    erscheinungsjahrFeld.setText(
            String.valueOf(buch.getErscheinungsjahr()));

    seitenzahlFeld.setText(
            String.valueOf(buch.getSeitenzahl()));

    verlagFeld.setText(buch.getVerlag());

    preisFeld.setText(
            String.valueOf(buch.getPreis()));

    gelesenFeld.setSelected(buch.isGelesen());
}

  
public void leeren() {

    titelFeld.setText("");
    autorFeld.setText("");
    erscheinungsjahrFeld.setText("");
    seitenzahlFeld.setText("");
    verlagFeld.setText("");
    preisFeld.setText("");
    gelesenFeld.setSelected(false);
}
 

    
}
