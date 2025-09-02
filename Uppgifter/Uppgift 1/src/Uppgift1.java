import java.util.Scanner;

public class Uppgift1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int kuponger = 10;
        boolean kör = true;

        while (kör && kuponger > 0) {
            System.out.println("\nVälkommen, välj attraktion!");
            System.out.println("1. Cirkuskarusellen (2 kuponger, inga krav)");
            System.out.println("2. Flygande Mattan (3 kuponger, minst 140 cm lång)");
            System.out.println("3. Pumpen (4 kuponger, minst 15 år)");
            System.out.println("4. Gå hem");
            System.out.print("Ange val: ");
            if (sc.hasNextInt()) {
                int val = sc.nextInt();

                if (val == 1) {
                    kuponger -= 2;
                    System.out.println("Du åkte Cirkuskarusellen!");
                } else if (val == 2) {
                    // Flygande Mattan
                    System.out.print("Ange din längd i cm: ");
                    if (sc.hasNextInt()) {
                        int längd = sc.nextInt();
                        if (längd >= 140) {
                            kuponger -= 3;
                            System.out.println("Du åkte Flygande Mattan!");
                        } else {
                            System.out.println("Du är tyvärr för kort.");
                        }
                    } else {
                        System.out.println("Fel: du måste skriva en siffra!");
                        sc.next();
                    }
                } else if (val == 3) {
                    // Pumpen
                    System.out.print("Ange din ålder: ");
                    if (sc.hasNextInt()) {
                        int ålder = sc.nextInt();
                        if (ålder >= 15) {
                            kuponger -= 4;
                            System.out.println("Du åkte Pumpen!");
                        } else {
                            System.out.println("Du är för ung.");
                        }
                    } else {
                        System.out.println("Fel: du måste skriva en siffra!");
                        sc.next();
                    }
                } else if (val == 4) {
                    kör = false;
                } else {
                    System.out.println("Fel: ogiltigt val!");
                }
            } else {
                System.out.println("Fel: du måste skriva en siffra!");
                sc.next(); // rensar bort felinput
            }

            System.out.println("Kuponger kvar: " + kuponger);
        }

        System.out.println("Dina kuponger är slut eller så valde du att gå hem.");
        sc.close();
    }
}