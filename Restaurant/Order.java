package Restaurant;

import java.util.ArrayList;

//Polymorphism
public class Order {

    //Encapsulation
    private ArrayList<MenuItem> items = new ArrayList<>();

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public double getTotalBill() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.calculateTotal();
        }
        return total;
    }

    public void showOrder() {
        for (MenuItem item : items) {
            System.out.println(item.getName() + " - " + item.calculateTotal());
        }
    }
}
