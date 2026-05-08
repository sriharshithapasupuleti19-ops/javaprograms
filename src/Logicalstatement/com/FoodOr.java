package Logicalstatement.com;
import java.util.Scanner;
public class FoodOr {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int item, qty;
        double price = 0, total = 0;
        char ch;

        do {
            System.out.println("\n--- Food Menu ---");
            System.out.println("1. Pizza - 200");
            System.out.println("2. Burger - 100");
            System.out.println("3. Biryani - 150");
            System.out.println("4. Coffee - 50");
            System.out.print("Select item: ");
            item = sc.nextInt();

            System.out.print("Enter quantity: ");
            qty = sc.nextInt();

            switch (item) {
                case 1: price = 200; break;
                case 2: price = 100; break;
                case 3: price = 150; break;
                case 4: price = 50; break;
                default:
                    System.out.println("Invalid item");
                    price = 0;
            }

            double bill = price * qty;
            total += bill;

            System.out.println("Bill for this order: " + bill);

            System.out.print("Do you want to continue? (Yes/No): ");
            ch = sc.next().charAt(0);

        } while (ch == 'Y' || ch == 'y');

        System.out.println("\nFinal Bill Amount: " + total);
        System.out.println("Thank you!");

        sc.close();
    }
}