import java.util.Arrays;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        // Тестирование класса Product
        System.out.println("ТЕСТИРОВАНИЕ ТОВАРОВ");
        Product p1 = new Product(101, "Смартфон X", 25000, "Электроника");
        Product p2 = new Product(102, "Ноутбук Y", 50000, "Компьютеры");
        Product p3 = new Product(101, "Смартфон Z", 28000, "Электроника"); // тот же id и категория
        Product p4 = new Product(103, "Наушники", 5000, "Аудио");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        System.out.println("Сравнение товаров:");
        System.out.println("p1.equals(p2): " + p1.equals(p2)); // false
        System.out.println("p1.equals(p3): " + p1.equals(p3)); // true
        System.out.println("p2.equals(p4): " + p2.equals(p4)); // false
        System.out.println("p1.equals(null): " + p1.equals(null)); // false

        System.out.println("ТЕСТИРОВАНИЕ ЗАКАЗОВ");
        Product[] basket1 = {p1, p2};
        Product[] basket2 = {p1, p2};
        Product[] basket3 = {p2, p1}; // другой порядок
        Product[] basket4 = {p1, p2, p4}; // другой состав

        Order o1 = new Order("Иван Иванов", basket1);
        Order o2 = new Order("Иван Иванов", basket2);
        Order o3 = new Order("Пётр Петров", basket1); // другой покупатель
        Order o4 = new Order("Иван Иванов", basket3); // другой порядок товаров
        Order o5 = new Order("Иван Иванов", basket4); // другой состав корзины

        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);
        System.out.println(o4);
        System.out.println(o5);

        System.out.println("Сравнение заказов:");
        System.out.println("o1.equals(o2): " + o1.equals(o2)); // true
        System.out.println("o1.equals(o3): " + o1.equals(o3)); // false (другой покупатель)
        System.out.println("o1.equals(o4): " + o1.equals(o4)); // false (порядок товаров)
        System.out.println("o1.equals(o5): " + o1.equals(o5)); // false (состав корзины)
        System.out.println("o1.equals(null): " + o1.equals(null)); // false

    }
}