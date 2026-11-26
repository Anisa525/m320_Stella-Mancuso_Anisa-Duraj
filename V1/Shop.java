import java.util.ArrayList;

public class Shop {
    private ArrayList<Produkt> produkte = new ArrayList<>();

    public Produkt sucheProdukt(String artikelnummer) {
        for (Produkt p : produkte) {
            if (p.getArtikelnummer().equals(artikelnummer)) {
                return p;
            }
        }
        return null;
    }

    public void produktVerkaufen(String artikelnummer) {
        Produkt p = sucheProdukt(artikelnummer);
        if (p != null) {
            p.verkaufen(); // geerbte Methode
        } else {
            System.out.println("Produkt " + artikelnummer + " nicht gefunden.");
        }
    }

    public void produktHinzufuegen(Produkt produkt) {
        produkte.add(produkt);
    }

    public void produktEntfernen(String artikelnummer) {
        Produkt p = sucheProdukt(artikelnummer);
        if (p != null) {
            produkte.remove(p);
        }
    }

    public void zeigeAlle() {
        for (Produkt p : produkte) {
            System.out.println(p);
        }
    }
}
