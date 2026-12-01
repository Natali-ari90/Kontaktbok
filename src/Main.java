
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class Main {

    private static final String FILNAMN = "kontakter.txt";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Contact> contacts = new ArrayList<>();

        // Läser in tidigare sparade kontakter
        lasKontakter(contacts);

        boolean running = true;

        // Menyn fortsätter visas tills användaren avslutar
        while (running) {

            visaMeny();

            Integer val = lasNummer(scanner);

            if (val == null) {
                continue;
            }

            switch (val) {

                case 1:
                    laggTillKontakt(contacts, scanner);
                    break;

                case 2:
                    visaKontakter(contacts);
                    break;

                case 3:
                    visaEnKontakt(contacts, scanner);
                    break;

                case 4:
                    redigeraKontakt(contacts, scanner);
                    break;

                case 5:
                    taBortKontakt(contacts, scanner);
                    break;

                case 6:
                    if (sparaKontakter(contacts)) {
                        running = false;
                        System.out.println("Tack för idag!");
                    }
                    break;

                default:
                    System.out.println("Ogiltigt val! Välj 1-6.");
            }
        }

        scanner.close();
    }

    // Visar kontaktbokens huvudmeny
    private static void visaMeny() {

        System.out.println("\n==========================");
        System.out.println("       KONTAKTBOKEN");
        System.out.println("==========================");
        System.out.println("1. Lägg till kontakt");
        System.out.println("2. Visa alla kontakter");
        System.out.println("3. Visa en kontakt");
        System.out.println("4. Redigera kontakt");
        System.out.println("5. Ta bort kontakt");
        System.out.println("6. Spara och avsluta");
        System.out.println("==========================");
        System.out.print("Ditt val: ");
    }

    // Hanterar fel om användaren skriver text istället för siffror
    private static Integer lasNummer(Scanner scanner) {

        try {
            return Integer.parseInt(scanner.nextLine().trim());

        } catch (NumberFormatException e) {
            System.out.println("Fel! Du måste ange ett heltal.");
            return null;
        }
    }

    // Lägger till en ny kontakt i kontaktlistan
    public static void laggTillKontakt(
            ArrayList<Contact> contacts, Scanner scanner) {

        System.out.println("\n--- Lägg till kontakt ---");

        System.out.print("Ange namn: ");
        String name = scanner.nextLine().trim();

        // Kontrollerar att namnet inte är tomt
        if (name.isEmpty()) {
            System.out.println("Namnet får inte vara tomt.");
            return;
        }

        System.out.print("Ange e-post: ");
        String email = scanner.nextLine().trim();

        System.out.print("Ange telefonnummer: ");
        String phone = scanner.nextLine().trim();

        // Skapar ett nytt kontaktobjekt
        Contact contact = new Contact(name, email, phone);

        // Lägger till kontakten i listan
        contacts.add(contact);

        System.out.println("Kontakten har lagts till!");
    }

    // Visar alla sparade kontakter
    public static void visaKontakter(ArrayList<Contact> contacts) {

        System.out.println("\n--- Mina kontakter ---");

        if (contacts.isEmpty()) {
            System.out.println("Kontaktlistan är tom.");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {

            System.out.println("\nKontakt nummer " + (i + 1));

            skrivKontakt(contacts.get(i));
        }

        System.out.println("Antal kontakter: " + contacts.size());
    }

    // Skriver ut uppgifterna för en kontakt
    private static void skrivKontakt(Contact contact) {

        System.out.println("Namn: " + contact.getName());
        System.out.println("E-post: " + contact.getEmail());
        System.out.println("Telefon: " + contact.getPhone());
        System.out.println("--------------------------");
    }

    // Låter användaren välja en kontakt genom dess nummer
    private static Contact valjKontakt(
            ArrayList<Contact> contacts, Scanner scanner) {

        visaKontakter(contacts);

        if (contacts.isEmpty()) {
            return null;
        }

        System.out.print("Ange kontaktens nummer i listan: ");

        Integer nummer = lasNummer(scanner);

        if (nummer == null) {
            return null;
        }

        // Kontrollerar att kontakten finns
        if (nummer < 1 || nummer > contacts.size()) {
            System.out.println("Kontakten finns inte.");
            return null;
        }

        // ArrayList börjar på index 0
        return contacts.get(nummer - 1);
    }

    // Visar en specifik kontakt
    public static void visaEnKontakt(
            ArrayList<Contact> contacts, Scanner scanner) {

        System.out.println("\n--- Visa en kontakt ---");

        Contact contact = valjKontakt(contacts, scanner);

        if (contact != null) {
            System.out.println("\nVald kontakt:");
            skrivKontakt(contact);
        }
    }

    // Redigerar en befintlig kontakt
    public static void redigeraKontakt(
            ArrayList<Contact> contacts, Scanner scanner) {

        System.out.println("\n--- Redigera kontakt ---");

        Contact contact = valjKontakt(contacts, scanner);

        if (contact == null) {
            return;
        }

        System.out.print("Ange nytt namn: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Namnet får inte vara tomt.");
            return;
        }

        System.out.print("Ange ny e-post: ");
        String email = scanner.nextLine().trim();

        System.out.print("Ange nytt telefonnummer: ");
        String phone = scanner.nextLine().trim();

        // Ändrar kontaktens uppgifter med setters
        contact.setName(name);
        contact.setEmail(email);
        contact.setPhone(phone);

        System.out.println("Kontakten har uppdaterats!");
    }

    // Tar bort en kontakt från kontaktlistan
    public static void taBortKontakt(
            ArrayList<Contact> contacts, Scanner scanner) {

        System.out.println("\n--- Ta bort kontakt ---");

        Contact contact = valjKontakt(contacts, scanner);

        if (contact != null) {

            contacts.remove(contact);

            System.out.println("Kontakten har tagits bort!");
        }
    }

    // Sparar alla kontakter i en textfil
    public static boolean sparaKontakter(
            ArrayList<Contact> contacts) {

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(FILNAMN))) {

            for (Contact contact : contacts) {

                writer.println(contact.getName());
                writer.println(contact.getEmail());
                writer.println(contact.getPhone());
            }

            if (writer.checkError()) {
                System.out.println("Fel vid sparning av kontakter.");
                return false;
            }

            System.out.println("Alla kontakter har sparats!");
            return true;

        } catch (IOException e) {

            System.out.println(
                    "Kunde inte spara kontakterna: " + e.getMessage());

            return false;
        }
    }

    // Läser in sparade kontakter när programmet startas
    public static void lasKontakter(ArrayList<Contact> contacts) {

        File file = new File(FILNAMN);

        // Kontrollerar om filen finns
        if (!file.exists()) {
            return;
        }

        try (Scanner fileScanner = new Scanner(file)) {

            while (fileScanner.hasNextLine()) {

                String name = fileScanner.nextLine();

                if (!fileScanner.hasNextLine()) {
                    System.out.println("Ofullständig kontakt i filen.");
                    break;
                }

                String email = fileScanner.nextLine();

                if (!fileScanner.hasNextLine()) {
                    System.out.println("Ofullständig kontakt i filen.");
                    break;
                }

                String phone = fileScanner.nextLine();

                if (!name.trim().isEmpty()) {

                    Contact contact = new Contact(name, email, phone);

                    contacts.add(contact);
                }
            }

            System.out.println(
                    "Antal inlästa kontakter: " + contacts.size());

        } catch (IOException e) {

            System.out.println(
                    "Kunde inte läsa kontakterna: " + e.getMessage());
        }
    }
}
