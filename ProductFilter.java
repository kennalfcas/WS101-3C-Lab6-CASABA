import java.util.*;
import java.util.stream.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ProductFilter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 850.00));
        products.add(new Product("Mouse", 25.00));
        products.add(new Product("Keyboard", 45.00));
        products.add(new Product("Monitor", 150.00));
        products.add(new Product("Headphones", 75.00));

        System.out.println("Available Products:");
        System.out.println("-------------------");
        for (Product p : products) {
            System.out.println(p.name + " - " + p.price);
        }
        System.out.println();

        System.out.print("Enter minimum price to filter: ");
        double minPrice = input.nextDouble();

        List<Product> expensiveProducts = products.stream()
                .filter(p -> p.price > minPrice)
                .toList();

        System.out.println("\nProducts with price greater than " + minPrice + ":");
        System.out.println("-----------------------------------------------");
        if (expensiveProducts.isEmpty()) {
            System.out.println("No products found.");
        } else {
            for (Product p : expensiveProducts) {
                System.out.println(p.name + " - " + p.price);
            }
        }

        System.out.println("\nTotal number of products found: " + expensiveProducts.size());

        input.close();
    }
}
