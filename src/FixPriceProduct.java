public class FixPriceProduct extends Product {
    private static final double FIXED_PRICE = 99.99;

    public FixPriceProduct(String name) {
        super(name);
    }

    @Override
    public double getPrice() {
        return FIXED_PRICE;
    }

    @Override
    public boolean isSpecial() {
        return true;  // товар с фиксированной ценой - специальный
    }

    @Override
    public String toString() {
        return name + ": Фиксированная цена " + FIXED_PRICE;
    }
}