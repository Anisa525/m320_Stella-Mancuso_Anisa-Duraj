# Zusammenfassung – Bank-Simulation (Java)

## 1. Klasse und Objekte
- Eine **Klasse** ist ein Bauplan für Objekte.
- Ein **Objekt** ist eine Instanz einer Klasse.
- Mit `new Konto()` erstellt man ein neues Objekt.

Beispiel:
```java
Konto anna = new Konto("Anna", 500);
```

## 2. Datenkapselung
- `private` schützt Attribute vor direktem Zugriff von aussen.
- `public` ermöglicht den Zugriff auf Methoden.
- Mit **Gettern** kann man private Attribute auslesen.

Beispiel:
```java
private double kontostand;
```

## 3. Konstruktor
- Wird beim Erstellen eines Objekts automatisch aufgerufen.
- Gibt dem Objekt seine Anfangswerte.

## 4. Methoden
- Methoden führen bestimmte Aktionen aus.
- `einzahlen()` erhöht den Kontostand.
- `abheben()` verringert den Kontostand.
- `anzeigen()` zeigt die Kontoinformationen.

## 5. Kommunikation zwischen Objekten
Bei einem Transfer kommunizieren zwei Konten miteinander.

```java
anna.transfer(ben, 250);
```
- Anna übergibt Ben als Zielkonto.
- 250 CHF werden von Anna abgezogen.
- 250 CHF werden Ben gutgeschrieben.

## 6. Zustand eines Objekts
Der Zustand wird durch die Attribute bestimmt.

Beispiel:
- Vorher: Anna hat 500 CHF.
- Einzahlung: 100 CHF.
- Nachher: Anna hat 600 CHF.

## 7. Primitive und komplexe Datentypen

**Primitive Datentypen:**
- `int` = ganze Zahl
- `double` = Kommazahl
- `boolean` = wahr oder falsch
- `char` = einzelnes Zeichen

**Referenzdatentypen:**
- `String` = Text
- `Konto` = eigene Klasse bzw. Objekttyp
- `ArrayList` = Liste

## Die wichtigsten Begriffe für die Besprechung

| Begriff | Bedeutung |
|---|---|
| `class` | Erstellt eine Klasse |
| `new` | Erstellt ein Objekt |
| `private` | Schützt Attribute |
| `public` | Von aussen zugänglich |
| `this` | Aktuelles Objekt |
| `void` | Gibt nichts zurück |
| `return` | Gibt einen Wert zurück |
| Konstruktor | Setzt Anfangswerte |
| Getter | Liest Attribute aus |
| Methode | Führt eine Aktion aus |
| Parameter | Übergibt Werte an Methoden |

**Tipp:** Besonders gut solltest du `private`, `this`, Konstruktor, Objekte und die Methode `transfer()` erklären können. Das sind zentrale Themen deines Kompetenznachweises.
