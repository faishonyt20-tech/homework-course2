import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        // Часть 1: Корзина (работает как раньше)
        ProductBasket basket = new ProductBasket();

        basket.addProduct(new SimpleProduct("Ноутбук", 50000));
        basket.addProduct(new SimpleProduct("Клавиатура", 2500));
        basket.addProduct(new DiscountedProduct("Смартфон", 30000, 20));
        basket.addProduct(new DiscountedProduct("Наушники", 5000, 15));
        basket.addProduct(new DiscountedProduct("Чехол", 1000, 10));
        basket.addProduct(new FixPriceProduct("Футболка"));
        basket.addProduct(new FixPriceProduct("Кружка"));
        basket.addProduct(new FixPriceProduct("Брелок"));

        System.out.println("=== СОДЕРЖИМОЕ КОРЗИНЫ ===");
        basket.printBasket();

        System.out.println("\n==================================================\n");

        // Часть 2: Поисковая система
        System.out.println("=== ПОИСКОВАЯ СИСТЕМА ===");

        SearchEngine searchEngine = new SearchEngine(20);

        // Добавляем товары
        searchEngine.add(new SimpleProduct("Ноутбук", 50000));
        searchEngine.add(new SimpleProduct("Клавиатура", 2500));
        searchEngine.add(new SimpleProduct("Мышь", 1500));
        searchEngine.add(new DiscountedProduct("Смартфон", 30000, 20));
        searchEngine.add(new DiscountedProduct("Наушники", 5000, 15));
        searchEngine.add(new FixPriceProduct("Футболка"));
        searchEngine.add(new FixPriceProduct("Кружка"));

        // Добавляем статьи
        searchEngine.add(new Article("Как выбрать ноутбук", "При выборе ноутбука важно обратить внимание на процессор и оперативную память"));
        searchEngine.add(new Article("Обзор смартфонов 2024", "Лучшие смартфоны этого года"));
        searchEngine.add(new Article("Уход за наушниками", "Как продлить жизнь вашим наушникам"));
        searchEngine.add(new Article("Мышь или тачпад", "Что удобнее для работы"));

        // Поиск 1
        System.out.println("\nПоиск: 'ноут'");
        Searchable[] results = searchEngine.search("ноут");
        for (int i = 0; i < results.length; i++) {
            if (results[i] != null) {
                System.out.println(results[i].getStringRepresentation());
            }
        }

        // Поиск 2
        System.out.println("\nПоиск: 'мыш'");
        results = searchEngine.search("мыш");
        for (int i = 0; i < results.length; i++) {
            if (results[i] != null) {
                System.out.println(results[i].getStringRepresentation());
            }
        }

        // Поиск 3
        System.out.println("\nПоиск: 'наушник'");
        results = searchEngine.search("наушник");
        for (int i = 0; i < results.length; i++) {
            if (results[i] != null) {
                System.out.println(results[i].getStringRepresentation());
            }
        }

        // Поиск 4 (ничего не найдёт)
        System.out.println("\nПоиск: 'телевизор'");
        results = searchEngine.search("телевизор");
        boolean found = false;
        for (int i = 0; i < results.length; i++) {
            if (results[i] != null) {
                System.out.println(results[i].getStringRepresentation());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Ничего не найдено");
        }
    }
}