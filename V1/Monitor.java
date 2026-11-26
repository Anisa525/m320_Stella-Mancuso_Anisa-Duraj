public class Monitor extends Produkt {
    private double bildschirmdiagonale;
    private String aufloesung;

    public Monitor(String produktname, String hersteller, double preis,
                   String artikelnummer, double bildschirmdiagonale, String aufloesung) {
        super(produktname, hersteller, preis, artikelnummer);
        this.bildschirmdiagonale = bildschirmdiagonale;
        this.aufloesung = aufloesung;
    }

    public double getBildschirmdiagonale() { return bildschirmdiagonale; }
    public String getAufloesung() { return aufloesung; }
}
