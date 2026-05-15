import java.util.*;
import java.util.stream.Collectors;

public class ProductBasket {
    private Map<String, List<Product>> productsMap;

    public ProductBasket() {
        this.productsMap = new HashMap<>();
    }

    // Добавление продукта (без изменений)
    public void addProduct(Product product) {
        String name = product.getName();
        productsMap.computeIfAbsent(name, k -> new ArrayList<>()).add(product);
    }

    // МЕТОД ПЕРЕПИСАН НА STREAM API (расчет общей стоимости)
    public double getTotalPrice() {
        return productsMap.values().stream()
                .flatMap(Collection::stream)
                .mapToDouble(Product::getPrice)
                .sum();
    }

    // ПРИВАТНЫЙ МЕТОД для подсчета специальных товаров
    private long getSpecialCount() {
        return productsMap.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();
    }

    // МЕТОД ПЕРЕПИСАН НА STREAM API (печать корзины)
    public void printBasket() {
        if (productsMap.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }

        // Вывод всех продуктов
        productsMap.values().stream()
                .flatMap(Collection::stream)
                .forEach(System.out::println);

        // Вывод итогов
        System.out.println("Итого: " + getTotalPrice());
        System.out.println("Специальных товаров: " + getSpecialCount());
    }

    // МЕТОД ПЕРЕПИСАН НА STREAM API (удаление продуктов по имени)
    public List<Product> removeProductByName(String name) {
        List<Product> removed = productsMap.remove(name);
        if (removed == null) {
            return new ArrayList<>();
        }
        return removed;
    }

    // МЕТОД ПЕРЕПИСАН НА STREAM API (проверка наличия продукта)
    public boolean containsProduct(String name) {
        return productsMap.containsKey(name);
    }

    public void clear() {
        productsMap.clear();
    }

    public List<Product> getAllProducts() {
        return productsMap.values().stream()
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
    }
}