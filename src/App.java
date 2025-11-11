import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArrayList<Fordon> fordon = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        boolean kör = true;
        while (kör) {
            System.out.println("\n--- Fordonsregister ---");
            System.out.println("1. Skapa Bil");
            System.out.println("2. Skapa Lastbil");
            System.out.println("3. Lista fordon");
            System.out.println("4. Avsluta");
            System.out.print("Val: ");

            int val = sc.hasNextInt() ? sc.nextInt() : -1;
            sc.nextLine(); // rensa radbyte

            if (val == 1) {
                System.out.print("Registreringsnummer (ABC123): ");
                String regnmrBil = sc.nextLine();
                System.out.print("Ägare: ");
                String ägareBil = sc.nextLine();
                System.out.print("Färg: ");
                String färgBil = sc.nextLine();
                System.out.print("Vikt: ");
                int viktBil = Integer.parseInt(sc.nextLine());
                System.out.print("Sittplatser: ");
                int sittplatser = Integer.parseInt(sc.nextLine());

                try {
                    Bil bil = new Bil(regnmrBil, ägareBil, färgBil, viktBil, sittplatser);
                    fordon.add(bil);
                    System.out.println("Bil skapad!");
                } catch (Exception e) {
                    System.out.println("Fel: " + e.getMessage());
                }

            } else if (val == 2) {
                System.out.print("Registreringsnummer (ABC123): ");
                String regnmrLastbil = sc.nextLine();
                System.out.print("Ägare: ");
                String ägareLastbil = sc.nextLine();
                System.out.print("Färg: ");
                String färgLastbil = sc.nextLine();
                System.out.print("Vikt: ");
                int viktLastbil = Integer.parseInt(sc.nextLine());
                System.out.print("Lastkapacitet: ");
                int lastkapacitet = Integer.parseInt(sc.nextLine());
                try {
                    Lastbil lastbil = new Lastbil(regnmrLastbil, ägareLastbil, färgLastbil, viktLastbil, lastkapacitet);
                    fordon.add(lastbil);
                    System.out.println("Lastbil skapad!");
                } catch (Exception e) {
                    System.out.println("Fel: " + e.getMessage());
                }

            } else if (val == 3) {
                System.out.println("\nLista fordon");
                if (fordon.isEmpty()) {
                    System.out.println("Inga fordon skapade ännu.");
                } else {
                    for (Fordon v : fordon) {
                        System.out.println(v);
                    }
                }

            } else if (val == 4) {
                System.out.println("Program avslutas.");
                kör = false;

            } else {
                System.out.println("Felaktigt val, försök igen.");
            }
        }
        sc.close();
    }
}

