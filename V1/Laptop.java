public class Laptop extends Produkt {
    private int ram;          // in GB
    private int speicherplatz; // in GB

    public Laptop(String produktname, String hersteller, double preis,
                  String artikelnummer, int ram, int speicherplatz) {
        super(produktname, hersteller, preis, artikelnummer);
        this.ram = ram;
        this.speicherplatz = speicherplatz;
    }

    public int getRam() { return ram; }
    public int getSpeicherplatz() { return speicherplatz; }

    public void test() {
        // System.out.println(preis);  // Fehler: preis ist private in Produkt
        System.out.println(getPreis()); // so geht es
    }
}
