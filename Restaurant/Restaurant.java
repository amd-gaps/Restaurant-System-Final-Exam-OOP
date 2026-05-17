package Restaurant;

import java.util.Scanner;

public class Restaurant {

    private Scanner scanner = new Scanner(System.in);
    private Order order = new Order();

    public void takeOrder() {
        try {
            System.out.println("==== FOOD MENU ====");
            System.out.println("1. Burger - 100PHP");
            System.out.println("2. Carbonara - 115PHP");
            System.out.println("3. Chicken Inasal - 500PHP");
            System.out.println("4. Fish Pilet - 150PHP");
            System.out.println("\n==== DRINKS MENU ====");
            System.out.println("5. Coke - 50PHP");
            System.out.println("6. Pineapple Juice - 50PHP");
            System.out.println("7. Kohi = 50PHP");

            System.out.print("Choose item: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Quantity: ");
                int qty = scanner.nextInt();

                if (qty <= 0) {
                    throw new InvalidOrderException("Quantity must be positive!");
                }

                order.addItem(new Food("Burger", 100, qty));

            } else if (choice == 2) {

                System.out.print("Quantity: ");
                int qty = scanner.nextInt();

                order.addItem(new Food("Carbonara", 115, qty));

            } else if (choice == 3){
                System.out.print("Quantity: ");
                int qty = scanner.nextInt();

                order.addItem(new Food("Chicken Inasal", 500, qty));
            } else if (choice == 4) {
                System.out.println("Quantity: ");
                int qty = scanner.nextInt();

                order.addItem(new Food("Chicken Pilet", 150, qty));

            } else if (choice == 5) {
                System.out.print("With ice? (Yes/No): ");
                boolean ice = scanner.nextBoolean();

                order.addItem(new Drink("Coke", 50, ice));

            } else if (choice == 6) {
                System.out.print("With ice? (Yes/No): ");
                boolean ice = scanner.nextBoolean();

                order.addItem(new Drink("Pineapple Juice", 50, ice));

            } else if (choice == 7) {
                System.out.print("With ice? (Yes/No): ");
                boolean ice = scanner.nextBoolean();

                order.addItem(new Drink("Kohi", 50, ice));

            } else {
                throw new InvalidOrderException("Invalid menu choice!");
            }

        } catch (InvalidOrderException e) {
            System.out.println("Order Error: " + e.getMessage());
        }
    }

    public void checkout() {
        order.showOrder();
        System.out.println("Total Bill: " + order.getTotalBill());
    }
}
