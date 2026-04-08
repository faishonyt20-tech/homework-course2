public abstract class Product {
    protected String name;

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getPrice();

    // Новый абстрактный метод
    public abstract boolean isSpecial();

    @Override
    public abstract String toString();
}