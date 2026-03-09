import java.util.HashMap;
import java.util.Scanner;
import java.util.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Cart {
    String name;
    int quantity;

    Cart(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }
}


public class Main {
    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();
        HashMap<String, Integer> cart = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        // product catalog
        products.add(new Product("Laptop", 65000));
        products.add(new Product("Phone", 25000));
        products.add(new Product("Tablet", 30000));
        products.add(new Product("Headphones", 2000));
        products.add(new Product("Keyboard", 1500));
        products.add(new Product("Mouse", 800));
        products.add(new Product("Monitor", 12000));
        products.add(new Product("Speaker", 3500));


        while (true) {

            System.out.println("\n1 View Products");
            System.out.println("2 Add to Cart");
            System.out.println("3 Remove from Cart");
            System.out.println("4 View Cart");
            System.out.println("5 Generate Bill");
            System.out.println("6 Exit");

            int input = sc.nextInt();

            switch (input) {
                case 1:
                    System.out.println("Available Products:");
                    for (Product p : products) {
                        System.out.println(p.name + " - ₹" + p.price);
                    }
                    break;

                case 2:
                    System.out.println("Enter product name:");
                    String name = sc.next();

                    System.out.println("Enter quantity:");
                    int qty = sc.nextInt();

                    cart.put(name, cart.getOrDefault(name, 0) + qty);
                    System.out.println("Added to cart");
                    break;

                case 3:
                    System.out.println("Enter product name to remove:");
                    String remove = sc.next();

                    cart.remove(remove);
                    System.out.println("Product removed");
                    break;

                case 4:
                    System.out.println("Cart Items:");
                    for (String key : cart.keySet()) {
                        System.out.println(key + " x " + cart.get(key));
                    }
                    break;

                case 5:
                    System.out.println("Your name");
                    String customerName = sc.next();
                    double subtotal = 0;

                    for (String item : cart.keySet()) {

                        int quantity = cart.get(item);

                        for (Product p : products) {
                            if (p.name.equalsIgnoreCase(item)) {
                                subtotal += p.price * quantity;
                            }
                        }
                    }

                    double gst = subtotal * 0.18;
                    double discount = 0;

                    if (subtotal > 50000) {
                        discount = 5000;
                    }

                    double finalAmount = subtotal + gst - discount;

                    System.out.println("\n----------------------------");
                    System.out.println("ShopSphere Order Summary");
                    System.out.println("----------------------------");

                    System.out.println("Customer: "+ customerName);
                    System.out.println("Order ID: ORD1025");

                    System.out.println("Items Ordered:");
                    for (String key : cart.keySet()) {
                        System.out.println(key + " x" + cart.get(key));
                    }

                    System.out.println("Subtotal: " + subtotal);
                    System.out.println("GST: " + gst);
                    System.out.println("Discount: " + discount);
                    System.out.println("Final Amount: " + finalAmount);
                    System.out.println("Order Status: Confirmed");

                    System.out.println("----------------------------");

                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}