package Restaurant;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Restaurant restaurant = new Restaurant();

        int choice;

        do {
            System.out.println("\n=== RESTAURANT SYSTEM ===");
            System.out.println("1. Take Order");
            System.out.println("2. Checkout");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    restaurant.takeOrder();
                    break;
                case 2:
                    restaurant.checkout();
                    break;
                case 3:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }
}