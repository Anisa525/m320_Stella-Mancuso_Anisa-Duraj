# Modul 320 – Serie E: Antworten

## 2. Gemeinsame Eigenschaften
1. **Nachteile bei separater Programmierung:** Code-Duplikate, mehr Aufwand, Änderungen müssen überall nachgeführt werden (fehleranfällig), schlechte Wartbarkeit, keine gemeinsame Typ-Basis (z.B. keine gemeinsame Liste).
2. **In die Superklasse Produkt:** produktname, hersteller, preis, artikelnummer, anLager.
3. **Nicht verschieben:** Die klassenspezifischen Attribute: RAM, Speicherplatz (Laptop), Displaygrösse, Dual-SIM (Smartphone), Bildschirmdiagonale, Auflösung (Monitor).

## 5. Geerbte Methoden
4. Weil Laptop von Produkt erbt (`extends`) und damit alle nicht-privaten Methoden übernimmt.
5. In der Klasse **Produkt**.
6. `anLager` wird auf `false` gesetzt (nur wenn es vorher `true` war).

## 6. Was geht nicht?
7. Nein, der Code kompiliert nicht.
8. `preis` ist `private` in Produkt. Private Attribute sind nur innerhalb der eigenen Klasse sichtbar, auch Subklassen sehen sie nicht (Kapselung).
9. Über den öffentlichen Getter `getPreis()` (oder `protected` Zugriff, aber Getter ist sauberer).

## 7. Ist jede Beziehung eine Vererbung?
- **Kunde extends Produkt:** Nein. Ein Kunde ist kein Produkt (IST-EIN-Beziehung falsch).
- **Bestellung extends Produkt:** Nein. Eine Bestellung ist kein Produkt, sie *enthält* Produkte (HAT-EIN / Assoziation).
- **Hersteller extends Produkt:** Nein. Ein Hersteller ist kein Produkt; ein Produkt *hat* einen Hersteller (Attribut bzw. Referenz auf Hersteller-Objekt).

## 8. Produktverwaltung
Laptop, Smartphone und Monitor sind alle **Produkte** (IST-EIN-Beziehung, Polymorphie). Ein Objekt einer Subklasse kann überall verwendet werden, wo der Supertyp erwartet wird.

## 9. Eine falsche Liste
10. `laptops.add(phone);`
11. Die Liste ist vom Typ `ArrayList<Laptop>`. Ein Smartphone ist kein Laptop (beide sind nur Geschwister unter Produkt).
12. `ArrayList<Produkt>` nimmt alle Subklassen auf (Laptop, Smartphone, Monitor, Drucker …).

## 11. Neue Subklasse
**Frage:** Musste Shop grundlegend verändert werden? → **Nein.** Shop arbeitet nur mit `Produkt`, Drucker wird einfach hinzugefügt. Das zeigt: Die Hierarchie ist gut erweiterbar (Open-Closed-Prinzip), neue Produkttypen brauchen keine Änderung an bestehendem Code.

## 12. Grenzfall Garantieverlängerung
`Garantieverlaengerung extends Produkt` ist **nicht sinnvoll**.
- **Passende Eigenschaften:** Name (produktname), Preis, Artikelnummer (evtl. Hersteller/Anbieter).
- **Unsinnige geerbte Elemente:** `anLager`, `isAnLager()`, `einlagern()`, `verkaufen()` (setzt anLager=false) – eine Garantie ist nicht physisch und nicht lagerbar.
- **Reicht IST-EIN?** Nein. Eine Garantieverlängerung ist zwar im Shop "etwas Verkäufliches", aber kein physisches Produkt. Die IST-EIN-Beziehung muss auch **semantisch und im Verhalten** (Liskov-Prinzip) stimmen, nicht nur "irgendwie" passen.
- **Probleme bei unbrauchbaren geerbten Funktionen:** Falsche Zustände (Garantie "an Lager"), Methoden die keinen Sinn ergeben oder Exceptions werfen müssen, verwirrende API, Verletzung des Liskov-Substitutionsprinzips, Fehler bei Lagerauswertung.
- **Besser:** Gemeinsame abstrakte Oberklasse/Interface für "Verkaufbares" (Name, Preis, Artikelnummer), davon `PhysischesProdukt` (mit Lager) und `Garantieverlaengerung`. Oder Interface `Verkaufbar`.
- **Beispiel aus der Aufgabe, wo Vererbung nicht sinnvoll ist:** Kunde / Bestellung / Hersteller `extends Produkt` (Aufgabe 7) sowie Garantieverlängerung.