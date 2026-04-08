import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        // ============ ЧАСТЬ 1: ПРОВЕРКА ВАЛИДАЦИИ ============
        System.out.println("=== ПРОВЕРКА ВАЛИДАЦИИ ТОВАРОВ ===\n");

        // Проверка SimpleProduct с неправильной ценой
        System.out.println("1. Проверка SimpleProduct (цена = 0):");
        try {
            SimpleProduct badPrice = new SimpleProduct("Телефон", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // Проверка SimpleProduct с отрицательной ценой
        System.out.println("\n2. Проверка SimpleProduct (цена = -100):");
        try {
            SimpleProduct negativePrice = new SimpleProduct("Телефон", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // Проверка DiscountedProduct с неправильной базовой ценой
        System.out.println("\n3. Проверка DiscountedProduct (базовая цена = 0):");
        try {
            DiscountedProduct badBasePrice = new DiscountedProduct("Смартфон", 0, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // Проверка DiscountedProduct с неправильной скидкой (>100)
        System.out.println("\n4. Проверка DiscountedProduct (скидка = 150):");
        try {
            DiscountedProduct badDiscount = new DiscountedProduct("Смартфон", 30000, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // Проверка DiscountedProduct с отрицательной скидкой
        System.out.println("\n5. Проверка DiscountedProduct (скидка = -10):");
        try {
            DiscountedProduct negativeDiscount = new DiscountedProduct("Смартфон", 30000, -10);
        } catch (IllegalArgumentException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // Проверка Product с пустым названием
        System.out.println("\n6. Проверка Product (пустое название):");
        try {
            SimpleProduct emptyName = new SimpleProduct("", 1000);
        } catch (IllegalArgumentException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // Проверка Product с названием из пробелов
        System.out.println("\n7. Проверка Product (название из пробелов):");
        try {
            SimpleProduct spacesName = new SimpleProduct("   ", 1000);
        } catch (IllegalArgumentException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // Проверка Product с null названием
        System.out.println("\n8. Проверка Product (название = null):");
        try {
            SimpleProduct nullName = new SimpleProduct(null, 1000);
        } catch (IllegalArgumentException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        System.out.println("\n" + "=".repeat(60) + "\n");

        // ============ ЧАСТЬ 2: ПОИСК ЛУЧШЕГО РЕЗУЛЬТАТА ============
        System.out.println("=== ПОИСК ЛУЧШЕГО РЕЗУЛЬТАТА ===\n");

        SearchEngine searchEngine = new SearchEngine(20);

        // Добавляем товары
        searchEngine.add(new SimpleProduct("Ноутбук", 50000));
        searchEngine.add(new SimpleProduct("Ноутбук игровой", 80000));
        searchEngine.add(new SimpleProduct("Клавиатура", 2500));
        searchEngine.add(new SimpleProduct("Мышь", 1500));
        searchEngine.add(new DiscountedProduct("Смартфон", 30000, 20));
        searchEngine.add(new DiscountedProduct("Наушники", 5000, 15));
        searchEngine.add(new FixPriceProduct("Футболка"));

        // Добавляем статьи
        searchEngine.add(new Article("Как выбрать ноутбук", "При выборе ноутбука ноутбук важно обратить внимание на процессор"));
        searchEngine.add(new Article("Обзор смартфонов 2024", "Лучшие смартфоны смартфоны этого года"));
        searchEngine.add(new Article("Ноутбук для программиста", "Какой ноутбук ноутбук выбрать для программирования"));
        searchEngine.add(new Article("Уход за наушниками", "Как продлить жизнь вашим наушникам"));

        // Сценарий 1: успешный поиск
        System.out.println("СЦЕНАРИЙ 1: УСПЕШНЫЙ ПОИСК");
        System.out.println("Поиск 'ноутбук':");
        try {
            Searchable best = searchEngine.findBestMatch("ноутбук");
            System.out.println("  Лучший результат: " + best.getStringRepresentation());
            System.out.println("  Содержимое: " + best.getSearchTerm());
        } catch (BestResultNotFound e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        System.out.println("\nПоиск 'смартфон':");
        try {
            Searchable best = searchEngine.findBestMatch("смартфон");
            System.out.println("  Лучший результат: " + best.getStringRepresentation());
            System.out.println("  Содержимое: " + best.getSearchTerm());
        } catch (BestResultNotFound e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // Сценарий 2: поиск без результатов
        System.out.println("\nСЦЕНАРИЙ 2: ПОИСК БЕЗ РЕЗУЛЬТАТОВ");
        System.out.println("Поиск 'телевизор':");
        try {
            Searchable best = searchEngine.findBestMatch("телевизор");
            System.out.println("  Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        System.out.println("\nПоиск 'велосипед':");
        try {
            Searchable best = searchEngine.findBestMatch("велосипед");
            System.out.println("  Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // Сценарий 3: поиск с null запросом
        System.out.println("\nСЦЕНАРИЙ 3: ПОИСК С NULL ЗАПРОСОМ");
        System.out.println("Поиск null:");
        try {
            Searchable best = searchEngine.findBestMatch(null);
            System.out.println("  Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("\n=== ВСЕ ТЕСТЫ ЗАВЕРШЕНЫ ===");
    }
}