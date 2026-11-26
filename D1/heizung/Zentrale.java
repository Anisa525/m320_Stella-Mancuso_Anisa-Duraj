public class Zentrale {

    // Die Zentrale kennt zwei Heizungen
    private Heizung wohnzimmer;
    private Heizung kueche;

    public Zentrale(Heizung wohnzimmer, Heizung kueche) {
        this.wohnzimmer = wohnzimmer;
        this.kueche = kueche;
    }

    // Objekte kommunizieren: Die Zentrale ruft Methoden der Heizungen auf
    // und gibt dabei einen Wert mit
    public void wohnzimmerSetzen(double temperatur) {
        wohnzimmer.setTemperatur(temperatur);
    }

    public void kuecheSetzen(double temperatur) {
        kueche.setTemperatur(temperatur);
    }

    public void alleAnzeigen() {
        wohnzimmer.anzeigen();
        kueche.anzeigen();
    }
}
