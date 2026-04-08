public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();

        // Добавляем разные типы товаров
        basket.addProduct(new SimpleProduct("Ноутбук", 50000));
        basket.addProduct(new SimpleProduct("Клавиатура", 2500));
        basket.addProduct(new DiscountedProduct("Смартфон", 30000, 20));
        basket.addProduct(new DiscountedProduct("Наушники", 5000, 15));
        basket.addProduct(new DiscountedProduct("Чехол", 1000, 10));
        basket.addProduct(new FixPriceProduct("Футболка"));
        basket.addProduct(new FixPriceProduct("Кружка"));
        basket.addProduct(new FixPriceProduct("Брелок"));

        // Выводим корзину
        System.out.println("=== СОДЕРЖИМОЕ КОРЗИНЫ ===");
        basket.printBasket();
    }
}