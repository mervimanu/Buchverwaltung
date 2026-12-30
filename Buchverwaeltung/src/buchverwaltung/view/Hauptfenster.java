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
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import javax.swing.JTextField;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;

/**
 * Swing-Ansicht mit Titelliste, Formular und Schaltflaechen fuer die sechs
 * Anwendungsfaelle.
 */
public class Hauptfenster extends JFrame {

    private JList<Buch> buchListe;
    private BuchFormular formular;
    private DefaultListModel<Buch> listenModell;
    private JButton hinzufuegenButton;
    private JButton bearbeitenButton;
    private JButton loeschenButton;
    private JButton speichernButton;
    private JButton ladenButton;
    private final JTextField suchfeld = new JTextField();

    public Hauptfenster() {
        setTitle("Bücherverwaltung");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        // Außenabstand der Benutzeroberfläche
        JPanel hauptPanel = new JPanel(new BorderLayout(15, 15));

        hauptPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        setContentPane(hauptPanel);

        // Hauptüberschrift erstellen
        JLabel ueberschrift = new JLabel(
                "Bücherverwaltung", SwingConstants.CENTER);

        ueberschrift.setFont(new Font("SansSerif", Font.BOLD, 26));
        ueberschrift.setForeground(Color.WHITE);
        ueberschrift.setBackground(new Color(41, 73, 104));
        ueberschrift.setOpaque(true);

        ueberschrift.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 20, 10));

        add(ueberschrift, BorderLayout.NORTH);

        // Bücherliste initialisieren
        listenModell = new DefaultListModel<>();
        buchListe = new JList<>(listenModell);

        buchListe.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        buchListe.setCellRenderer((liste, buch, index, ausgewaehlt, fokus)
                -> new DefaultListCellRenderer().getListCellRendererComponent(
                        liste, buch.getTitel(), index, ausgewaehlt, fokus));

        // Bücherliste gestalten
        buchListe.setFont(new Font("SansSerif", Font.PLAIN, 15));
        buchListe.setFixedCellHeight(30);
        buchListe.setSelectionBackground(new Color(41, 73, 104));
        buchListe.setSelectionForeground(Color.WHITE);

        JScrollPane listenScrollPane = new JScrollPane(buchListe);

// Suchfeld gestalten
        suchfeld.setFont(new Font("SansSerif", Font.PLAIN, 14));
        suchfeld.setPreferredSize(new Dimension(250, 30));

// Suchbereich erstellen
        JPanel suchPanel = new JPanel(new BorderLayout(0, 5));

        suchPanel.add(
                new JLabel("Titel oder Autor suchen:"),
                BorderLayout.NORTH
        );

        suchPanel.add(suchfeld, BorderLayout.CENTER);

// Bücherliste und Suchfeld zusammenfassen
        JPanel listenPanel = new JPanel(new BorderLayout(0, 10));

        listenPanel.setPreferredSize(new Dimension(250, 0));

        listenPanel.setBorder(
                BorderFactory.createTitledBorder("Bücherliste")
        );

        listenPanel.add(suchPanel, BorderLayout.NORTH);
        listenPanel.add(listenScrollPane, BorderLayout.CENTER);

        add(listenPanel, BorderLayout.WEST);
        // Buchformular initialisieren und hinzufügen
        formular = new BuchFormular();
        add(formular, BorderLayout.CENTER);

// Schaltflächen erstellen
        hinzufuegenButton = new JButton("Hinzufügen");
        bearbeitenButton = new JButton("Bearbeiten");
        loeschenButton = new JButton("Löschen");
        speichernButton = new JButton("Speichern");
        ladenButton = new JButton("Laden");
        JButton leerenButton = new JButton("Formular leeren");
// Schaltflächen gestalten
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 15));

        JButton[] buttons = {
            hinzufuegenButton,
            bearbeitenButton,
            loeschenButton,
            speichernButton,
            ladenButton,
            leerenButton
        };

        for (JButton button : buttons) {

            button.setFont(new Font("SansSerif", Font.BOLD, 13));
            button.setPreferredSize(new Dimension(130, 35));
            button.setBackground(new Color(41, 73, 104));
            button.setForeground(Color.WHITE);
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setBorderPainted(false);
            button.setFocusPainted(false);

            buttonPanel.add(button);
        }

// Löschbutton farblich hervorheben
        loeschenButton.setBackground(new Color(170, 55, 55));
// Formular leeren
        leerenButton.setBackground(new Color(100, 116, 139));
        leerenButton.addActionListener(e -> formularLeeren());

        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Schaltflaechen und Listenauswahl mit den Methoden des Controllers
     * verbinden.
     */
    public void controllerVerbinden(BuchController controller) {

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
        suchfeld.getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                suchen();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                suchen();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                suchen();
            }

            private void suchen() {
                controller.buecherSuchen(suchfeld.getText());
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

    public Buch eingabenLesen(int buchId) {
        return formular.eingabenLesen(buchId);
    }

    public void buchImFormularAnzeigen(Buch buch) {
        formular.buchAnzeigen(buch);
    }

    public void formularLeeren() {
        buchListe.clearSelection();
        formular.leeren();
    }

    /**
     * Dateiauswahl mit JFileChooser; bei Abbruch Optional.empty() zurueckgeben.
     */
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

    public boolean loeschenBestaetigen(String titel) {
        int antwort = JOptionPane.showConfirmDialog(
                this,
                "Möchten Sie das Buch \"" + titel
                + "\" wirklich löschen?",
                "Buch löschen",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        return antwort == JOptionPane.YES_OPTION;
    }

    public void erfolgAnzeigen(String meldung) {
        JOptionPane.showMessageDialog(
                this,
                meldung,
                "Erfolg",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
