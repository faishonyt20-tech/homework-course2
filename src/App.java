import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        // ============ ЧАСТЬ 1: ПРОВЕРКА КОРЗИНЫ С MAP ============
        System.out.println("=== ПРОДУКТОВАЯ КОРЗИНА (С MAP) ===\n");

        ProductBasket basket = new ProductBasket();

        // Добавляем товары (в том числе дубликаты для проверки)
        basket.addProduct(new SimpleProduct("Ноутбук", 50000));
        basket.addProduct(new SimpleProduct("Клавиатура", 2500));
        basket.addProduct(new DiscountedProduct("Смартфон", 30000, 20));
        basket.addProduct(new DiscountedProduct("Наушники", 5000, 15));
        basket.addProduct(new SimpleProduct("Мышь", 1500));
        basket.addProduct(new FixPriceProduct("Футболка"));
        basket.addProduct(new FixPriceProduct("Кружка"));
        basket.addProduct(new SimpleProduct("Ноутбук", 45000)); // второй ноутбук
        basket.addProduct(new DiscountedProduct("Ноутбук", 40000, 10)); // третий ноутбук

        System.out.println("=== ИСХОДНАЯ КОРЗИНА ===");
        basket.printBasket();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Тест удаления существующего продукта
        System.out.println("=== УДАЛЕНИЕ СУЩЕСТВУЮЩЕГО ПРОДУКТА ===");
        String productToRemove = "Ноутбук";
        System.out.println("Удаляем: '" + productToRemove + "'");

        List<Product> removed = basket.removeProductByName(productToRemove);
        System.out.println("Удалено продуктов: " + removed.size());
        for (Product p : removed) {
            System.out.println("  - " + p.getName() + ": " + p.getPrice());
        }

        System.out.println("\n=== КОРЗИНА ПОСЛЕ УДАЛЕНИЯ ===");
        basket.printBasket();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Тест удаления несуществующего продукта
        System.out.println("=== УДАЛЕНИЕ НЕСУЩЕСТВУЮЩЕГО ПРОДУКТА ===");
        String nonExistent = "Телевизор";
        System.out.println("Удаляем: '" + nonExistent + "'");

        List<Product> removed2 = basket.removeProductByName(nonExistent);
        if (removed2.isEmpty()) {
            System.out.println("Список удаленных продуктов пуст");
        } else {
            System.out.println("Удалено: " + removed2.size());
        }

        System.out.println("\n" + "=".repeat(60) + "\n");

        // ============ ЧАСТЬ 2: ПОИСК С ВОЗВРАТОМ MAP ============
        System.out.println("=== ПОИСКОВАЯ СИСТЕМА (С Map) ===\n");

        SearchEngine searchEngine = new SearchEngine();

        // Добавляем товары
        searchEngine.add(new SimpleProduct("Ноутбук", 50000));
        searchEngine.add(new SimpleProduct("Игровой ноутбук", 80000));
        searchEngine.add(new SimpleProduct("Клавиатура", 2500));
        searchEngine.add(new SimpleProduct("Мышь", 1500));
        searchEngine.add(new DiscountedProduct("Смартфон", 30000, 20));
        searchEngine.add(new DiscountedProduct("Наушники", 5000, 15));
        searchEngine.add(new FixPriceProduct("Футболка"));
        searchEngine.add(new FixPriceProduct("Кружка"));

        // Добавляем статьи
        searchEngine.add(new Article("Как выбрать ноутбук", "При выборе ноутбука важно обратить внимание на процессор"));
        searchEngine.add(new Article("Обзор смартфонов 2024", "Лучшие смартфоны этого года"));
        searchEngine.add(new Article("Ноутбук для программиста", "Какой ноутбук выбрать для программирования"));
        searchEngine.add(new Article("Уход за наушниками", "Как продлить жизнь вашим наушникам"));
        searchEngine.add(new Article("Игровые ноутбуки", "Топ игровых ноутбуков 2024"));

        // Поиск с возвратом Map (отсортированной по именам)
        System.out.println("=== ПОИСК 'ноут' (результаты отсортированы по имени) ===\n");

        Map<String, Searchable> searchResults = searchEngine.search("ноут");

        System.out.println("Найдено результатов: " + searchResults.size());
        System.out.println("Результаты (в алфавитном порядке):");
        for (Map.Entry<String, Searchable> entry : searchResults.entrySet()) {
            System.out.println("  - " + entry.getKey() + " (" + entry.getValue().getContentType() + ")");
        }

        System.out.println("\n=== ПОИСК 'смартфон' ===\n");
        searchResults = searchEngine.search("смартфон");
        System.out.println("Найдено результатов: " + searchResults.size());
        for (Map.Entry<String, Searchable> entry : searchResults.entrySet()) {
            System.out.println("  - " + entry.getKey() + " (" + entry.getValue().getContentType() + ")");
        }

        System.out.println("\n=== ПОИСК 'телевизор' (нет результатов) ===\n");
        searchResults = searchEngine.search("телевизор");
        System.out.println("Найдено результатов: " + searchResults.size());

        System.out.println("\n" + "=".repeat(60));
        System.out.println("\n=== ВСЕ ТЕСТЫ ЗАВЕРШЕНЫ ===");
    }
}