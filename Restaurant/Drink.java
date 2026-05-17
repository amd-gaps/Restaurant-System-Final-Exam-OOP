package Restaurant;

//Inheritance
public class Drink extends MenuItem {

    private boolean withIce;

    public Drink(String name, double price, boolean withIce) {
        super(name, price);
        this.withIce = withIce;
    }

    @Override
    public double calculateTotal() {
        if (withIce) {
            return price + 5; // ice charge
        }
        return price;
    }
}
