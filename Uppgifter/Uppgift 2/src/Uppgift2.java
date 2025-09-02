import java.util.Scanner;

public class Uppgift2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean kör = true;

        while (kör) {
            System.out.println("\nMeny:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraktion");
            System.out.println("3. Multiplikation");
            System.out.println("4. Division");
            System.out.println("5. Avsluta");
            System.out.print("Ange val: ");

            try {
                int val = sc.nextInt();

                if (val == 5) {
                    kör = false;
                    System.out.println("Avslutar programmet...");
                    continue;
                }

                System.out.print("Ange tal 1: ");
                int a = sc.nextInt();
                System.out.print("Ange tal 2: ");
                int b = sc.nextInt();

                double resultat = 0;

                switch (val) {
                    case 1 -> resultat = add(a, b);
                    case 2 -> resultat = subtract(a, b);
                    case 3 -> resultat = multiply(a, b);
                    case 4 -> resultat = divide(a, b);
                    default -> System.out.println("Fel: ogiltigt val!");
                }

                System.out.println("Resultat: " + resultat);

            } catch (Exception e) {
                System.out.println("Fel: du måste skriva siffror!");
                sc.nextLine(); // rensar bort felaktig inmatning
            }
        }

        sc.close();
    }

    public static double add(int a, int b) {
        return a + b;
    }
    public static double subtract(int a, int b) {
        return a - b;
    }
    public static double multiply(int a, int b) {
        return a * b;
    }
    public static double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Fel: division med 0!");
            return 0;
        }
        return (double) a / b;
    }
}