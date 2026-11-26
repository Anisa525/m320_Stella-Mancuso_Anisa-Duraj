public class Main {

    public static void main(String[] args) {

        // Objekte erstellen
        Heizung wohnzimmer = new Heizung("Wohnzimmer", 21);
        Heizung kueche = new Heizung("Küche", 19);
        Zentrale zentrale = new Zentrale(wohnzimmer, kueche);

        System.out.println("Am Anfang:");
        zentrale.alleAnzeigen();

        // Zustand ändern über die Zentrale
        zentrale.wohnzimmerSetzen(24);

        System.out.println("\nNach dem Ändern:");
        zentrale.alleAnzeigen();

        // Ungültiger Wert wird abgelehnt
        System.out.println();
        zentrale.kuecheSetzen(40);

        // Das geht NICHT, weil temperatur private ist:
        // wohnzimmer.temperatur = 99;
    }
}
