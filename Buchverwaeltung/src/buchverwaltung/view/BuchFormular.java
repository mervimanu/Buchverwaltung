package buchverwaltung.view;
// test
import buchverwaltung.model.Buch;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.BorderFactory;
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
    setLayout(new GridBagLayout());
    setBorder(BorderFactory.createTitledBorder("Buchinformationen"));

    titelFeld = new JTextField(25);
    autorFeld = new JTextField(25);
    erscheinungsjahrFeld = new JTextField(25);
    seitenzahlFeld = new JTextField(25);
    verlagFeld = new JTextField(25);
    preisFeld = new JTextField(25);
    gelesenFeld = new JCheckBox();

    GridBagConstraints gbc = new GridBagConstraints();

    gbc.insets = new Insets(10, 10, 10, 10);
    gbc.anchor = GridBagConstraints.WEST;

    String[] beschriftungen = {
        "Titel:",
        "Autor:",
        "Erscheinungsjahr:",
        "Seitenzahl:",
        "Verlag:",
        "Preis:",
        "Gelesen:"
    };

    java.awt.Component[] felder = {
        titelFeld,
        autorFeld,
        erscheinungsjahrFeld,
        seitenzahlFeld,
        verlagFeld,
        preisFeld,
        gelesenFeld
    };

    for (int i = 0; i < beschriftungen.length; i++) {

        gbc.gridx = 0;
        gbc.gridy = i;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;

        add(new JLabel(beschriftungen[i]), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        add(felder[i], gbc);
    }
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
