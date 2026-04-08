import java.util.List;

public class App {
    public static void main(String[] args) {
        // ============ ЧАСТЬ 1: КОРЗИНА И УДАЛЕНИЕ ПРОДУКТОВ ============
        System.out.println("=== ЧАСТЬ 1: ПРОДУКТОВАЯ КОРЗИНА ===\n");

        ProductBasket basket = new ProductBasket();

        // Добавляем товары (в том числе дубликаты для проверки удаления)
        basket.addProduct(new SimpleProduct("Ноутбук", 50000));
        basket.addProduct(new SimpleProduct("Клавиатура", 2500));
        basket.addProduct(new DiscountedProduct("Смартфон", 30000, 20));
        basket.addProduct(new DiscountedProduct("Наушники", 5000, 15));
        basket.addProduct(new SimpleProduct("Мышь", 1500));
        basket.addProduct(new FixPriceProduct("Футболка"));
        basket.addProduct(new FixPriceProduct("Кружка"));
        basket.addProduct(new SimpleProduct("Ноутбук", 45000)); // второй ноутбук
        basket.addProduct(new DiscountedProduct("Ноутбук", 40000, 10)); // третий ноутбук со скидкой

        System.out.println("=== ИСХОДНАЯ КОРЗИНА ===");
        basket.printBasket();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // СЦЕНАРИЙ 1: Удаление существующего продукта
        System.out.println("=== СЦЕНАРИЙ 1: УДАЛЕНИЕ СУЩЕСТВУЮЩЕГО ПРОДУКТА ===");
        String productToRemove = "Ноутбук";
        System.out.println("Удаляем продукт: '" + productToRemove + "'");

        List<Product> removed = basket.removeProductByName(productToRemove);

        System.out.println("\nУдаленные продукты (" + removed.size() + " шт.):");
        if (removed.isEmpty()) {
            System.out.println("  Список пуст");
        } else {
            for (Product product : removed) {
                System.out.println("  - " + product.toString());
            }
        }

        System.out.println("\n=== КОРЗИНА ПОСЛЕ УДАЛЕНИЯ ===");
        basket.printBasket();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // СЦЕНАРИЙ 2: Удаление несуществующего продукта
        System.out.println("=== СЦЕНАРИЙ 2: УДАЛЕНИЕ НЕСУЩЕСТВУЮЩЕГО ПРОДУКТА ===");
        String nonExistentProduct = "Телевизор";
        System.out.println("Удаляем продукт: '" + nonExistentProduct + "'");

        List<Product> removed2 = basket.removeProductByName(nonExistentProduct);

        System.out.println("\nУдаленные продукты (" + removed2.size() + " шт.):");
        if (removed2.isEmpty()) {
            System.out.println("  Список пуст");
        } else {
            for (Product product : removed2) {
                System.out.println("  - " + product.toString());
            }
        }

        System.out.println("\n=== КОРЗИНА ПОСЛЕ УДАЛЕНИЯ ===");
        basket.printBasket();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // ============ ЧАСТЬ 2: ПОИСКОВАЯ СИСТЕМА СО СПИСКАМИ ============
        System.out.println("=== ЧАСТЬ 2: ПОИСКОВАЯ СИСТЕМА ===\n");

        SearchEngine searchEngine = new SearchEngine();

        // Добавляем товары
        searchEngine.add(new SimpleProduct("Ноутбук", 50000));
        searchEngine.add(new SimpleProduct("Ноутбук игровой", 80000));
        searchEngine.add(new SimpleProduct("Клавиатура", 2500));
        searchEngine.add(new SimpleProduct("Мышь", 1500));
        searchEngine.add(new DiscountedProduct("Смартфон", 30000, 20));
        searchEngine.add(new DiscountedProduct("Наушники", 5000, 15));
        searchEngine.add(new FixPriceProduct("Футболка"));

        // Добавляем статьи
        searchEngine.add(new Article("Как выбрать ноутбук", "При выборе ноутбука важно обратить внимание на процессор"));
        searchEngine.add(new Article("Обзор смартфонов 2024", "Лучшие смартфоны этого года"));
        searchEngine.add(new Article("Ноутбук для программиста", "Какой ноутбук выбрать для программирования"));
        searchEngine.add(new Article("Уход за наушниками", "Как продлить жизнь вашим наушникам"));
        searchEngine.add(new Article("Игровые ноутбуки", "Топ игровых ноутбуков 2024"));

        // Демонстрация поиска (возвращает ВСЕ результаты)
        System.out.println("=== ПОИСК (ВСЕ РЕЗУЛЬТАТЫ) ===\n");

        String[] searches = {"ноутбук", "смартфон", "мышь", "телевизор"};

        for (String search : searches) {
            System.out.println("Поиск: '" + search + "'");
            List<Searchable> results = searchEngine.search(search);

            if (results.isEmpty()) {
                System.out.println("  Результатов не найдено");
            } else {
                System.out.println("  Найдено результатов: " + results.size());
                for (Searchable item : results) {
                    System.out.println("    - " + item.getStringRepresentation());
                }
            }
            System.out.println();
        }

        // Демонстрация поиска лучшего результата
        System.out.println("=== ПОИСК ЛУЧШЕГО РЕЗУЛЬТАТА ===\n");

        System.out.println("Поиск 'ноутбук':");
        try {
            Searchable best = searchEngine.findBestMatch("ноутбук");
            System.out.println("  Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        System.out.println("\nПоиск 'телевизор':");
        try {
            Searchable best = searchEngine.findBestMatch("телевизор");
            System.out.println("  Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("\n=== ВСЕ ТЕСТЫ ЗАВЕРШЕНЫ ===");
    }
}