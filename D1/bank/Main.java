public class Main {

    public static void main(String[] args) {

        // Zwei Objekte der Klasse Konto erstellen
        Konto anna = new Konto("Anna", 500);
        Konto ben = new Konto("Ben", 200);

        System.out.println("Am Anfang:");
        anna.anzeigen();
        ben.anzeigen();

        // Zustand ändern
        anna.einzahlen(100);
        ben.abheben(50);

        System.out.println("\nNach Einzahlen und Abheben:");
        anna.anzeigen();
        ben.anzeigen();

        // Objekte kommunizieren
        anna.transfer(ben, 250);

        System.out.println("\nNach Transfer von Anna an Ben:");
        anna.anzeigen();
        ben.anzeigen();

        // Das geht NICHT, weil kontostand private ist:
        // anna.kontostand = 1000000;
    }
}
