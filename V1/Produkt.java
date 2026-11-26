public class Produkt {
    private String produktname;
    private String hersteller;
    private double preis;
    private String artikelnummer;
    private boolean anLager;

    public Produkt(String produktname, String hersteller, double preis, String artikelnummer) {
        this.produktname = produktname;
        this.hersteller = hersteller;
        this.preis = preis;
        this.artikelnummer = artikelnummer;
        this.anLager = true;
    }

    public String getProduktname() { return produktname; }
    public String getHersteller() { return hersteller; }
    public double getPreis() { return preis; }
    public String getArtikelnummer() { return artikelnummer; }
    public boolean isAnLager() { return anLager; }

    public void verkaufen() {
        if (anLager) {
            anLager = false;
            System.out.println(produktname + " wurde verkauft.");
        } else {
            System.out.println(produktname + " ist nicht an Lager.");
        }
    }

    public void einlagern() {
        anLager = true;
    }

    @Override
    public String toString() {
        return produktname + " (" + hersteller + "), CHF " + preis + ", Nr. " + artikelnummer + ", an Lager: " + anLager;
    }
}
