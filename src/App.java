import java.util.List;
import java.util.Set;

public class App {
    public static void main(String[] args) {
        // ============ ЧАСТЬ 1: ПРОДУКТОВАЯ КОРЗИНА (STREAM API) ============
        System.out.println("=== ПРОДУКТОВАЯ КОРЗИНА (STREAM API) ===\n");

        ProductBasket basket = new ProductBasket();

        // Добавляем товары
        basket.addProduct(new SimpleProduct("Ноутбук", 50000));
        basket.addProduct(new SimpleProduct("Клавиатура", 2500));
        basket.addProduct(new DiscountedProduct("Смартфон", 30000, 20));
        basket.addProduct(new DiscountedProduct("Наушники", 5000, 15));
        basket.addProduct(new SimpleProduct("Мышь", 1500));
        basket.addProduct(new FixPriceProduct("Футболка"));
        basket.addProduct(new FixPriceProduct("Кружка"));
        basket.addProduct(new SimpleProduct("Ноутбук", 45000));
        basket.addProduct(new DiscountedProduct("Ноутбук", 40000, 10));

        System.out.println("=== ИСХОДНАЯ КОРЗИНА ===");
        basket.printBasket();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Удаление продукта
        System.out.println("=== УДАЛЕНИЕ ПРОДУКТА 'Ноутбук' ===");
        List<Product> removed = basket.removeProductByName("Ноутбук");
        System.out.println("Удалено продуктов: " + removed.size());

        System.out.println("\n=== КОРЗИНА ПОСЛЕ УДАЛЕНИЯ ===");
        basket.printBasket();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // ============ ЧАСТЬ 2: ПОИСКОВАЯ СИСТЕМА (STREAM API) ============
        System.out.println("=== ПОИСКОВАЯ СИСТЕМА (STREAM API) ===\n");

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
        searchEngine.add(new Article("Игровые ноутбуки 2024 года", "Топ игровых ноутбуков 2024"));

        System.out.println("=== ПОИСК 'ноут' (сортировка: от длинного имени к короткому) ===\n");

        Set<Searchable> results = searchEngine.search("ноут");

        System.out.println("Найдено результатов: " + results.size());
        System.out.println("Результаты (от самого длинного имени к самому короткому):");
        int index = 1;
        for (Searchable item : results) {
            String name = item.getSearchableName();
            System.out.println(index + ". \"" + name + "\" (длина: " + name.length() + ") - " + item.getContentType());
            index++;
        }

        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("=== ПОИСК 'смартфон' ===\n");

        results = searchEngine.search("смартфон");
        System.out.println("Найдено результатов: " + results.size());
        for (Searchable item : results) {
            System.out.println("  - \"" + item.getSearchableName() + "\" (" + item.getContentType() + ")");
        }

        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("=== ПОИСК 'телевизор' (нет результатов) ===\n");

        results = searchEngine.search("телевизор");
        System.out.println("Найдено результатов: " + results.size());

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Демонстрация findBestMatch
        System.out.println("=== ПОИСК ЛУЧШЕГО РЕЗУЛЬТАТА ===\n");

        try {
            Searchable best = searchEngine.findBestMatch("ноутбук");
            System.out.println("Лучший результат для 'ноутбук': " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== ВСЕ ТЕСТЫ ЗАВЕРШЕНЫ ===");
    }
}