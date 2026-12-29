package app;

import entities.Product;
import util.PriceUpdate;

import java.util.ArrayList;
import java.util.List;

public class Program {
    static void main() {

        List<Product> list = new ArrayList<>();

        list.add(new Product("Tv", 900.0));
        list.add(new Product("Mouse", 50.0));
        list.add(new Product("Tablet", 350.50));
        list.add(new Product("HD Case", 80.99));

        list.forEach(Product::staticPriceUpdate);

        list.forEach(System.out::println);
    }
}
