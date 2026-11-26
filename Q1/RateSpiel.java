package Q1;

// Importiert die Klassen für Zufallszahlen und Benutzereingaben
import java.util.Random;
import java.util.Scanner;

public class RateSpiel {

    // KONSTANTEN: Diese Werte können nicht verändert werden
    private static final int MIN = 1;
    private static final int MAX = 100;
    private static final int MAX_VERSUCHE = 7;

    // Scanner liest die Eingaben des Benutzers ein
    private Scanner scanner = new Scanner(System.in);

    // Random erzeugt eine zufällige Zahl
    private Random random = new Random();

    // VARIABLEN: Diese Werte können verändert werden
    private int gespielt = 0;
    private int gewonnen = 0;


    // START-METHODE: Steuert das Hauptmenü des Programms
    public void start() {

        // Boolean speichert true oder false
        boolean laeuft = true;

        // WHILE-SCHLEIFE: Wiederholt das Menü, solange laeuft true ist
        while (laeuft) {

            // Zeigt das Menü an
            zeigeMenue();

            // Liest die Auswahl des Benutzers ein
            int wahl = scanner.nextInt();

            // IF-BEDINGUNGEN: Entscheiden, was ausgeführt wird
            if (wahl == 1) {

                // Startet ein neues Spiel
                spielen();

            } else if (wahl == 2) {

                // Zeigt die Statistik an
                zeigeStatistik();

            } else if (wahl == 0) {

                // Beendet die Schleife und somit das Menü
                laeuft = false;
                System.out.println("Tschüss!");

            } else {

                // Wird ausgeführt, wenn eine falsche Auswahl gemacht wird
                System.out.println("Ungültige Auswahl.");
            }
        }
    }


    // METHODE: Zeigt das Hauptmenü an
    // private bedeutet, dass die Methode nur innerhalb dieser Klasse
    // direkt aufgerufen werden kann
    private void zeigeMenue() {

        System.out.println();
        System.out.println("=== Zahlen-Rate-Spiel ===");
        System.out.println("1) Neues Spiel");
        System.out.println("2) Statistik");
        System.out.println("0) Beenden");
        System.out.print("Auswahl: ");
    }


    // METHODE: Hier findet das eigentliche Ratespiel statt
    private void spielen() {

        // Erstellt eine zufällige Zahl zwischen MIN und MAX
        int geheim = random.nextInt(MAX - MIN + 1) + MIN;

        // Zählt die bisherigen Versuche
        int versuche = 0;

        // Speichert, ob die Zahl bereits erraten wurde
        boolean gefunden = false;

        System.out.println("Ich denke an eine Zahl zwischen " + MIN + " und " + MAX + ".");
        System.out.println("Du hast " + MAX_VERSUCHE + " Versuche.");

        // WHILE-SCHLEIFE:
        // Das Spiel läuft, solange die Zahl nicht gefunden wurde
        // und noch Versuche übrig sind
        while (!gefunden && versuche < MAX_VERSUCHE) {

            // Fordert den Benutzer zur Eingabe auf
            System.out.print("Dein Tipp: ");

            // Liest den Tipp ein
            int tipp = scanner.nextInt();

            // Erhöht die Anzahl der Versuche um 1
            versuche++;

            // Überprüft, ob der Tipp richtig ist
            if (tipp == geheim) {

                gefunden = true;

            } else if (tipp < geheim) {

                // Wenn der Tipp kleiner ist als die gesuchte Zahl
                System.out.println("Zu klein!");

            } else {

                // Wenn der Tipp grösser ist als die gesuchte Zahl
                System.out.println("Zu gross!");
            }
        }

        // Erhöht die Anzahl gespielter Spiele um 1
        gespielt++;

        // Überprüft, ob das Spiel gewonnen wurde
        if (gefunden) {

            // Erhöht die Anzahl der gewonnenen Spiele
            gewonnen++;

            System.out.println("Richtig! Versuche: " + versuche);

        } else {

            // Wird ausgeführt, wenn alle Versuche aufgebraucht sind
            System.out.println("Verloren! Die Zahl war " + geheim + ".");
        }
    }


    // METHODE: Zeigt die Spielstatistik an
    private void zeigeStatistik() {

        // Gibt die Anzahl gespielter Spiele aus
        System.out.println("Gespielt: " + gespielt);

        // Gibt die Anzahl gewonnener Spiele aus
        System.out.println("Gewonnen: " + gewonnen);

        // Überprüft, ob überhaupt schon Spiele gespielt wurden
        if (gespielt > 0) {

            // Berechnet die Gewinnquote in Prozent
            // double erlaubt Zahlen mit Nachkommastellen
            double quote = (double) gewonnen / gespielt * 100;

            // Gibt die Gewinnquote aus
            System.out.println("Gewinnquote: " + quote + " %");
        }
    }


    // MAIN-METHODE: Hier startet das Java-Programm
    public static void main(String[] args) {

        // Erstellt ein neues Objekt der Klasse RateSpiel
        RateSpiel spiel = new RateSpiel();

        // Ruft die Start-Methode auf
        spiel.start();
    }
}
