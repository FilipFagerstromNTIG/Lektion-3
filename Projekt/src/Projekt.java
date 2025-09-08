import java.util.InputMismatchException;
import java.util.Scanner;

public class Projekt {
    public static int safeIntInput(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Ogiltig inmatning, skriv ett heltal!\n");
                sc.nextLine();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        boolean kör = true;

        while (kör) {
            System.out.println("\nMeny:");
            System.out.println("1. Lägg till passagerare");
            System.out.println("2. Antal lediga platser");
            System.out.println("3. Beräkna vinsten");
            System.out.println("4. Avsluta");

            int val = safeIntInput(sc, "Val: ");

            if (val == 1) {
                int födelsedatum = safeIntInput(sc, "Ange födelsedatum (YYYYMMDD): ");

                boolean bokad = false;
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == 0) {
                        arr[i] = födelsedatum;
                        System.out.println("Bokning lyckades på plats " + (i + 1));
                        bokad = true;
                        break;
                    }
                }
                if (!bokad) {
                    System.out.print("Bussen är full!");
                }
            } else if (val == 2) {
                int lediga = 0;
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == 0) {
                        lediga++;
                    }
                }
                System.out.println("Antal lediga platser: " + lediga);
            } else if (val == 3) {
                int bokade = 0;
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] != 0) {
                        bokade++;
                    }
                }
                double pris = 299.90;
                double vinst = bokade * pris;
                // System.out.println("Nuvarande vinst: " + vinst + "kr");
                System.out.printf("Nuvarande vinst: %.2f kr%n", vinst);
            } else if (val == 4) {
                kör = false;
            }
        }
    }
}
