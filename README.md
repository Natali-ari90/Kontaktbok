
# 📒 Kontaktboken

## Om projektet

Kontaktboken är en individuell examination i kursen
Programmering i Java.

Programmet är en terminalbaserad kontaktbok där användaren
kan hantera sina kontakter genom en interaktiv meny.

## 👩‍💻 Utvecklare

Natalie Ari

## Funktioner

| Menyval | Funktion |
|---|---|
| 1 | Lägg till kontakt |
| 2 | Visa alla kontakter |
| 3 | Visa en specifik kontakt |
| 4 | Redigera kontakt |
| 5 | Ta bort kontakt |
| 6 | Spara och avsluta |

Varje kontakt innehåller namn, e-postadress och telefonnummer.

## 📁 Projektstruktur

- Main.java – Huvudprogram och programmets funktioner.
- Contact.java – Klass som beskriver en kontakt.
- kontakter.txt – Textfil för sparade kontaktuppgifter.
- README.md – Dokumentation av projektet.

## Programmeringskoncept

Projektet använder följande koncept inom Java:

- Klasser och objekt
- Konstruktorer
- Privata fält
- Getters och setters
- Variabler och datatyper
- If/else
- Switch
- While-loopar och for-loopar
- ArrayList
- Metoder med parametrar och returvärden
- Try/catch och felhantering
- Filhantering

## 💾 Sparning av kontakter

Kontakterna sparas i textfilen kontakter.txt när
användaren väljer att spara och avsluta programmet.

När programmet startas igen läses tidigare sparade
kontakter automatiskt in.

## 🛡️ Felhantering

Programmet hanterar följande situationer:

- Ogiltiga menyval.
- Bokstäver och decimaltal istället för heltal.
- Tomma namn.
- Tomma kontaktlistor.
- Kontakter som inte finns.
- Fel vid läsning och skrivning av filer.


