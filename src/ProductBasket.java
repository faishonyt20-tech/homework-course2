import java.util.*;

public class ProductBasket {
    private Map<String, List<Product>> productsMap;

    public ProductBasket() {
        this.productsMap = new HashMap<>();
    }

    // Добавление продукта
    public void addProduct(Product product) {
        String name = product.getName();
        // computeIfAbsent - если списка нет, создает новый ArrayList
        productsMap.computeIfAbsent(name, k -> new ArrayList<>()).add(product);
    }

    // Подсчет общей стоимости
    public double getTotalPrice() {
        double total = 0;
        for (List<Product> productList : productsMap.values()) {
            for (Product product : productList) {
                total += product.getPrice();
            }
        }
        return total;
    }

    // Подсчет количества специальных товаров
    public int getSpecialProductsCount() {
        int count = 0;
        for (List<Product> productList : productsMap.values()) {
            for (Product product : productList) {
                if (product.isSpecial()) {
                    count++;
                }
            }
        }
        return count;
    }

    // Печать корзины
    public void printBasket() {
        if (productsMap.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }

        for (List<Product> productList : productsMap.values()) {
            for (Product product : productList) {
                System.out.println(product.toString());
            }
        }
        System.out.println("Итого: " + getTotalPrice());
        System.out.println("Специальных товаров: " + getSpecialProductsCount());
    }

    // Удаление продуктов по имени (возвращает список удаленных)
    public List<Product> removeProductByName(String name) {
        List<Product> removed = productsMap.remove(name);
        if (removed == null) {
            return new ArrayList<>();
        }
        return removed;
    }

    // Проверка наличия продукта
    public boolean containsProduct(String name) {
        return productsMap.containsKey(name);
    }

    // Очистка корзины
    public void clear() {
        productsMap.clear();
    }

    // Получение всех продуктов (для отладки)
    public List<Product> getAllProducts() {
        List<Product> all = new ArrayList<>();
        for (List<Product> productList : productsMap.values()) {
            all.addAll(productList);
        }
        return all;
    }
}