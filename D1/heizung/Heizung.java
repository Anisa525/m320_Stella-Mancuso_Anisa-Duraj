public class Heizung {

    // private = von aussen nicht direkt veränderbar (Datenkapselung)
    private String raum;          // komplexer Datentyp
    private double temperatur;    // primitiver Datentyp

    public Heizung(String raum, double temperatur) {
        this.raum = raum;
        this.temperatur = temperatur;
    }

    public double getTemperatur() {
        return temperatur;
    }

    // Der Wert wird übergeben, die Temperatur (Zustand) ändert sich
    public void setTemperatur(double neueTemperatur) {
        if (neueTemperatur >= 10 && neueTemperatur <= 28) {
            temperatur = neueTemperatur;
        } else {
            System.out.println(raum + ": Temperatur muss zwischen 10 und 28 Grad sein!");
        }
    }

    public void anzeigen() {
        System.out.println(raum + ": " + temperatur + " Grad");
    }
}
