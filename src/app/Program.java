package app;

import entities.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Program {
    static void main() {

        List<Product> list = new ArrayList<>();

        list.add(new Product("Tv", 900.0));
        list.add(new Product("Mouse", 50.0));
        list.add(new Product("Tablet", 350.50));
        list.add(new Product("HD Case", 80.99));
        Consumer<Product> cons = p -> {
            p.setPrice(p.getPrice() * 1.1);
        };
        list.forEach(cons);

        list.forEach(System.out::println);
    }
}
