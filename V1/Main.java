import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Shop shop = new Shop();

        shop.produktHinzufuegen(new Laptop("ThinkPad X1", "Lenovo", 1899.0, "L-001", 16, 512));
        shop.produktHinzufuegen(new Laptop("MacBook Air", "Apple", 1299.0, "L-002", 8, 256));
        shop.produktHinzufuegen(new Smartphone("Galaxy S24", "Samsung", 899.0, "S-001", 6.2, true));
        shop.produktHinzufuegen(new Smartphone("iPhone 15", "Apple", 949.0, "S-002", 6.1, true));
        shop.produktHinzufuegen(new Monitor("UltraSharp", "Dell", 449.0, "M-001", 27.0, "2560x1440"));
        shop.produktHinzufuegen(new Monitor("Odyssey", "Samsung", 599.0, "M-002", 32.0, "3840x2160"));
        shop.produktHinzufuegen(new Drucker("LaserJet", "HP", 299.0, "D-001", false, true, 30));
        shop.produktHinzufuegen(new Drucker("EcoTank", "Epson", 349.0, "D-002", true, true, 15));

        shop.zeigeAlle();

        System.out.println("--- Verkaufen ---");
        shop.produktVerkaufen("L-001");
        shop.produktVerkaufen("L-001"); // schon verkauft
        shop.produktVerkaufen("X-999"); // existiert nicht
        System.out.println(shop.sucheProdukt("L-001"));

        // Aufgabe 9: falsche Liste
        ArrayList<Laptop> laptops = new ArrayList<>();
        Laptop laptop = new Laptop("Test", "Test", 1.0, "T-1", 8, 256);
        Smartphone phone = new Smartphone("Test", "Test", 1.0, "T-2", 6.0, false);
        laptops.add(laptop);
        // laptops.add(phone); // Compilerfehler: Smartphone ist kein Laptop
    }
}
