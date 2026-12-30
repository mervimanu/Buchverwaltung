# Buchverwaltung

## 1. Projektbeschreibung

Die Buchverwaltung ist eine Java-Anwendung mit grafischer Benutzeroberfläche (Java Swing). Sie ermöglicht die Verwaltung einer persönlichen Büchersammlung.

Mit der Anwendung können Bücher hinzugefügt, angezeigt, bearbeitet, gelöscht, gesucht und sortiert werden. Außerdem können die Buchdaten gespeichert und später wieder geladen werden.

## 2. Technische Voraussetzungen

Für die Ausführung des Projekts werden folgende Komponenten benötigt:

- Java JDK 21
- Apache NetBeans IDE
- UTF-8 als Zeichencodierung

## 3. Projekt öffnen und starten

1. Apache NetBeans öffnen.
2. Im Menü **File → Open Project** auswählen.
3. Den Projektordner `Buchverwaeltung` auswählen.
4. Das Projekt öffnen.
5. Die Hauptklasse `buchverwaltung.Buchverwaltung` starten.

## 4. Projektaufbau

Das Projekt ist in mehrere Klassen unterteilt. Jede Klasse übernimmt eine bestimmte Aufgabe.

| Klasse | Aufgabe |
|---|---|
| Buchverwaltung | Programmeinstieg und Initialisierung der Anwendung |
| Buch | Speicherung der Buchdaten |
| BuchlistenModell | Verwaltung der Bücherliste |
| BuchValidierung | Überprüfung der Buchdaten |
| BuchController | Koordination zwischen Modell und Benutzeroberfläche |
| Hauptfenster | Darstellung des Hauptfensters |
| BuchFormular | Eingabe und Anzeige der Buchdaten |
| DateiVerwaltung | Speichern und Laden der Buchdaten |

## 5. Klassendiagramm

Das Klassendiagramm zeigt die Struktur des Projekts und die Beziehungen zwischen den einzelnen Klassen.

## 6. Funktionen der Anwendung

Die Anwendung bietet folgende Funktionen:

- Alle Bücher anzeigen.
- Neue Bücher hinzufügen.
- Vorhandene Bücher bearbeiten.
- Bücher löschen.
- Bücher nach Titel oder Autor suchen.
- Bücher nach verschiedenen Kriterien sortieren.
- Gelesene und ungelesene Bücher filtern.
- Buchdaten speichern.
- Gespeicherte Buchdaten laden.
- Statistiken über die Bücher anzeigen.

## 7. Verwaltung der Buchdaten

Für jedes Buch werden folgende Informationen gespeichert:

- Buch-ID
- Titel
- Autor
- Erscheinungsjahr
- Seitenzahl
- Verlag
- Preis
- Lesestatus (gelesen oder ungelesen)

Die Buchdaten werden über das Formular eingegeben und können anschließend gespeichert werden.

## 8. Datenvalidierung

Vor dem Hinzufügen oder Bearbeiten eines Buches werden die Eingaben überprüft.

Dabei werden unter anderem folgende Bedingungen kontrolliert:

- Der Titel darf nicht leer sein.
- Das Erscheinungsjahr muss positiv sein.
- Die Seitenzahl muss positiv sein.
- Der Preis darf nicht negativ oder ungültig sein.

Bei fehlerhaften Eingaben wird eine Fehlermeldung angezeigt.

## 9. Speichern und Laden

Die Buchdaten können in einer Datei gespeichert werden. Über die Ladefunktion können die gespeicherten Daten zu einem späteren Zeitpunkt wieder in die Anwendung eingelesen werden.

Wenn ungespeicherte Änderungen vorhanden sind, wird vor dem Laden oder Schließen der Anwendung eine Bestätigung angefordert.

## 10. Projektstruktur

Die Anwendung ist nach dem Model-View-Controller-Prinzip (MVC) aufgebaut:

- **Model:** Verwaltet die Buchdaten und die Geschäftslogik.
- **View:** Stellt die grafische Benutzeroberfläche dar.
- **Controller:** Verbindet Model und View und verarbeitet die Benutzeraktionen.

Die DateiVerwaltung übernimmt zusätzlich die Speicherung und das Laden der Daten.

## 11. Ziel des Projekts

Ziel des Projekts ist die Entwicklung einer übersichtlichen und benutzerfreundlichen Anwendung zur Verwaltung von Büchern. Gleichzeitig werden die Kenntnisse in Java, objektorientierter Programmierung, grafischer Benutzeroberfläche und Dateiverarbeitung angewendet.
