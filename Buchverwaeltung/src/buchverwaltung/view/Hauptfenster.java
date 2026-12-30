package buchverwaltung.view;

import buchverwaltung.controller.BuchController;
import buchverwaltung.model.Buch;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import javax.swing.JFrame;
import javax.swing.JList;
import java.awt.BorderLayout;
import javax.swing.DefaultListModel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.FlowLayout;
import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import javax.swing.JComboBox;
import javax.swing.JLabel;
/** Swing-Ansicht mit Titelliste, Formular und Schaltflaechen fuer die sechs Anwendungsfaelle. */
public class Hauptfenster extends JFrame {
    private JList<Buch> buchListe;
    private BuchFormular formular;
    private DefaultListModel<Buch> listenModell;    
    private JButton hinzufuegenButton;
    private JButton bearbeitenButton;
    private JButton loeschenButton;
    private JButton speichernButton;
    private JButton ladenButton;
    private JComboBox<String> sortierBox;


    public Hauptfenster() {
    setTitle("Bücherverwaltung");
    setSize(900, 600);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    // Sortierfunktion vorbereiten
String[] sortierOptionen = {
    "Titel (A-Z)",
    "Autor (A-Z)",
    "Erscheinungsjahr",
    "Preis"
};

sortierBox = new JComboBox<>(sortierOptionen);

JPanel sortierPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

sortierPanel.add(new JLabel("Sortieren nach:"));
sortierPanel.add(sortierBox);

add(sortierPanel, BorderLayout.NORTH);

    // Bücherliste initialisieren
    listenModell = new DefaultListModel<>();
    buchListe = new JList<>(listenModell);

    buchListe.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION);

buchListe.setCellRenderer((liste, buch, index, ausgewaehlt, fokus) ->
    new DefaultListCellRenderer().getListCellRendererComponent(
        liste, buch.getTitel(), index, ausgewaehlt, fokus));

    add(new JScrollPane(buchListe), BorderLayout.WEST);
    // Buchformular initialisieren und hinzufügen
formular = new BuchFormular();
add(formular, BorderLayout.CENTER);

// Schaltflächen erstellen
hinzufuegenButton = new JButton("Hinzufügen");
bearbeitenButton = new JButton("Bearbeiten");
loeschenButton = new JButton("Löschen");
speichernButton = new JButton("Speichern");
ladenButton = new JButton("Laden");

// Schaltflächen in einem Panel gruppieren
JPanel buttonPanel = new JPanel(new FlowLayout());

buttonPanel.add(hinzufuegenButton);
buttonPanel.add(bearbeitenButton);
buttonPanel.add(loeschenButton);
buttonPanel.add(speichernButton);
buttonPanel.add(ladenButton);

add(buttonPanel, BorderLayout.SOUTH);
}
  

    /** Schaltflaechen und Listenauswahl mit den Methoden des Controllers verbinden. */
    
public void controllerVerbinden(BuchController controller) {
    sortierBox.addActionListener(
        e -> controller.listeAktualisieren());

    hinzufuegenButton.addActionListener(
            e -> controller.buchHinzufuegen());

    bearbeitenButton.addActionListener(
            e -> controller.buchAendern());

    loeschenButton.addActionListener(
            e -> controller.buchEntfernen());

    speichernButton.addActionListener(
            e -> controller.speichern());

    ladenButton.addActionListener(
            e -> controller.laden());

    buchListe.addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            controller.auswahlGeaendert();
        }
    });
}


    public void buecherAnzeigen(List<Buch> buecher) {
    listenModell.clear();

    for (Buch buch : buecher) {
        listenModell.addElement(buch);
    }
}
       
public Optional<Buch> ausgewaehltesBuch() {
    return Optional.ofNullable(buchListe.getSelectedValue());
}  
public String getSortierKriterium() {
    return (String) sortierBox.getSelectedItem();
}
public Buch eingabenLesen(int buchId) {
    return formular.eingabenLesen(buchId);
}
public void buchImFormularAnzeigen(Buch buch) {
    formular.buchAnzeigen(buch);
}

public void formularLeeren() {
    formular.leeren();
}


    /** Dateiauswahl mit JFileChooser; bei Abbruch Optional.empty() zurueckgeben. */
    
public Optional<Path> dateiZumSpeichernWaehlen() {

    JFileChooser dateiAuswahl = new JFileChooser();

    int ergebnis = dateiAuswahl.showSaveDialog(this);

    if (ergebnis == JFileChooser.APPROVE_OPTION) {
        return Optional.of(
            dateiAuswahl.getSelectedFile().toPath()
        );
    }

    return Optional.empty();
}


    
public Optional<Path> dateiZumLadenWaehlen() {

    JFileChooser dateiAuswahl = new JFileChooser();

    int ergebnis = dateiAuswahl.showOpenDialog(this);

    if (ergebnis == JFileChooser.APPROVE_OPTION) {
        return Optional.of(
            dateiAuswahl.getSelectedFile().toPath()
        );
    }

    return Optional.empty();
}


    
public void fehlerAnzeigen(String nachricht) {
    JOptionPane.showMessageDialog(
        this,
        nachricht,
        "Fehler",
        JOptionPane.ERROR_MESSAGE
    );
}

}
