public class SimpleProduct extends Product {
    private double price;

    public SimpleProduct(String name, double price) {
        super(name);
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public boolean isSpecial() {
        return false;  // обычный товар - не специальный
    }

    @Override
    public String toString() {
        return name + ": " + getPrice();
    }
}