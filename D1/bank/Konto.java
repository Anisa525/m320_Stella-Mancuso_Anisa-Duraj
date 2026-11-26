public class Konto {

    // private = von aussen nicht direkt veränderbar (Datenkapselung)
    private String besitzer; // komplexer Datentyp
    private double kontostand; // primitiver Datentyp

    public Konto(String besitzer, double kontostand) {
        this.besitzer = besitzer;
        this.kontostand = kontostand;
    }

    public String getBesitzer() {
        return besitzer;
    }

    public double getKontostand() {
        return kontostand;
    }

    // Der Wert "betrag" wird übergeben, der Kontostand (Zustand) ändert sich
    public void einzahlen(double betrag) {
        kontostand = kontostand + betrag;
    }

    public void abheben(double betrag) {
        if (betrag <= kontostand) {
            kontostand = kontostand - betrag;
        } else {
            System.out.println("Nicht genug Geld auf dem Konto!");
        }
    }

    // Objekte kommunizieren: Dieses Konto ruft eine Methode vom anderen Konto auf
    public void transfer(Konto ziel, double betrag) {
        if (betrag > 0 && betrag <= kontostand) {
            this.abheben(betrag);
            ziel.einzahlen(betrag);
            System.out.println("Transfer erfolgreich!");
        } else {
            System.out.println("Transfer nicht möglich!");
        }
    }

    public void anzeigen() {
        System.out.println(besitzer + ": " + kontostand + " CHF");
    }
}
