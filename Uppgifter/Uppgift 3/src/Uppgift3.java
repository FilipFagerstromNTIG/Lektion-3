import java.util.InputMismatchException;
import java.util.Scanner;

public class Uppgift3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        boolean kör = true;

        while (kör) {
            try {
                System.out.println("\nMENY:");
                System.out.println("1. Lägg in tal i arrayen på en viss plats");
                System.out.println("2. Nollställ ett tal i arrayen på en viss plats");
                System.out.println("3. Flytta tal i arrayen från en plats till en annan");
                System.out.println("4. Avsluta");
                System.out.print("Array: ");
                for (int tal : arr) System.out.print(tal + " ");
                System.out.print("\nAnge val: ");

                int val = sc.nextInt();   // kan kasta InputMismatchException

                if (val == 1) {
                    System.out.print("Ange plats: ");
                    int plats = sc.nextInt();
                    System.out.print("Ange tal: ");
                    int tal = sc.nextInt();
                    arr[plats] = tal;     // kan kasta ArrayIndexOutOfBoundsException
                } else if (val == 2) {
                    System.out.print("Ange plats: ");
                    int plats = sc.nextInt();
                    arr[plats] = 0;
                } else if (val == 3) {
                    System.out.print("Från plats: ");
                    int från = sc.nextInt();
                    System.out.print("Till plats: ");
                    int till = sc.nextInt();
                    arr[till] = arr[från];
                    arr[från] = 0;
                } else if (val == 4) {
                    kör = false;
                }
            } catch (InputMismatchException e) {
                System.out.println("Fel: du måste skriva ett heltal.");
                sc.nextLine(); // rensar felaktig input
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Fel: ogiltigt index. Tillåtna index är 0 till 3.");
            }
        }
        sc.close();
    }
}