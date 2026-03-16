package org.skypro.skyshop;

import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.basket.ProductBasket;

public class App {
    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("ТЕСТИРОВАНИЕ КОРЗИНЫ ТОВАРОВ");
        System.out.println("=================================\n");

        // Шаг 6.2: Создайте продукты
        Product apple = new Product("Яблоко", 50);
        Product banana = new Product("Банан", 70);
        Product orange = new Product("Апельсин", 80);
        Product pear = new Product("Груша", 65);
        Product kiwi = new Product("Киви", 90);
        Product mango = new Product("Манго", 150); // Этот не влезет

        // Шаг 6.3: Создайте корзину
        ProductBasket basket = new ProductBasket();

        // Шаг 6.4: Добавление продуктов
        System.out.println("--- Шаг 1: Добавление продуктов ---");
        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(orange);
        System.out.println("Добавлено 3 продукта\n");

        // Шаг 6.5: Заполнение корзины до конца
        System.out.println("--- Шаг 2: Заполнение корзины ---");
        basket.addProduct(pear);
        basket.addProduct(kiwi);
        basket.addProduct(mango); // Должно вывести сообщение
        System.out.println();

        // Шаг 6.6: Печать содержимого
        System.out.println("--- Шаг 3: Содержимое корзины ---");
        basket.printBasket();
        System.out.println();

        // Шаг 6.7: Получение стоимости
        System.out.println("--- Шаг 4: Общая стоимость ---");
        System.out.println("Стоимость: " + basket.getTotalCost() + "\n");

        // Шаг 6.8: Поиск существующего товара
        System.out.println("--- Шаг 5: Поиск товара 'Банан' ---");
        if (basket.containsProduct("Банан")) {
            System.out.println("Товар найден!\n");
        } else {
            System.out.println("Товар не найден\n");
        }

        // Шаг 6.9: Поиск несуществующего товара
        System.out.println("--- Шаг 6: Поиск товара 'Ананас' ---");
        if (basket.containsProduct("Ананас")) {
            System.out.println("Товар найден!\n");
        } else {
            System.out.println("Товар не найден\n");
        }

        // Шаг 6.10: Очистка корзины
        System.out.println("--- Шаг 7: Очистка корзины ---");
        basket.clearBasket();
        System.out.println("Корзина очищена\n");

        // Шаг 6.11: Печать пустой корзины
        System.out.println("--- Шаг 8: Пустая корзина ---");
        basket.printBasket();
        System.out.println();

        // Шаг 6.12: Стоимость пустой корзины
        System.out.println("--- Шаг 9: Стоимость пустой корзины ---");
        System.out.println("Стоимость: " + basket.getTotalCost() + "\n");

        // Шаг 6.13: Поиск в пустой корзине
        System.out.println("--- Шаг 10: Поиск в пустой корзине ---");
        if (basket.containsProduct("Банан")) {
            System.out.println("Товар найден!");
        } else {
            System.out.println("Товар не найден");
        }
    }
}