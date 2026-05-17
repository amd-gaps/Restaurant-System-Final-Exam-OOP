package Restaurant;

//Abstract
public abstract class MenuItem {

    //Encapsulation
    protected String name;
    protected double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public abstract double calculateTotal();

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}