package Restaurant;

//Inheritance
public class Food extends MenuItem {

    private int quantity;

    public Food(String name, double price, int quantity) {
        super(name, price);
        this.quantity = quantity;
    }

    @Override
    public double calculateTotal() {
        return price * quantity;
    }
}