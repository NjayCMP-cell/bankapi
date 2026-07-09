import java.util.ArrayList;
import java.util.List;

public class EcommerceCart {

    static class Product {
        String name;
        double price;
        String category;

        Product(String name, double price, String category ) {
            this.name = name;
            this.price = price;
            this.category = category;
        }
        public String toString() {
            return name + " - $" + price + " [" + category + "]";
        }


        
    }
    public static void main(String[] args) {
        List<Product> cart = new ArrayList<>();
        cart.add(new Product("Iphone18", 800.00, "Gadget"));
        cart.add(new Product("Versace", 1500.00 , "Clothing"));
        cart.add(new Product("Fried egg", 500.00, "Food"));
        cart.add(new Product("Headphone", 50.00, "Gadget"));
        cart.add(new Product("Iphone16", 650.00, "Gadget"));


    

        System.out.println("=== Products over $100 (lambda way) ===");
        cart.stream().filter(item -> item.price > 100).forEach(System.out::println);

        System.out.println("=== Gadgets only ===");
        cart.stream().filter(item -> item.category.equals("Gadget")).forEach(System.out::println);

        System.out.println("=== Product Names Only ===");
        cart.stream().map(item -> item.name).forEach(System.out::println);

        System.out.println("=== Sorted by Price ===");
        cart.stream().sorted((a,b) -> Double.compare(a.price, b.price)).forEach(System.out::println);



    }

}
