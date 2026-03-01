import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Product {

    private String name;
    private double price;

    
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}


class ShoppingCart {

    private List<Product> products;

  
    public ShoppingCart() {
        products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
        System.out.println(product.getName() + " added to cart.");
    }


    public void removeProduct(String productName) {

        Iterator<Product> iterator = products.iterator();
        boolean removed = false;

        while (iterator.hasNext()) {
            Product p = iterator.next();
            if (p.getName().equalsIgnoreCase(productName)) {
                iterator.remove();
                System.out.println(productName + " removed from cart.");
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println(productName + " not found in cart.");
        }
    }

    public double calculateTotalCost() {

        double total = 0;

        for (Product p : products) {
            total += p.getPrice();
        }

        return total;
    }

    
    public void displayCart() {

        if (products.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("\nShopping Cart");

        for (Product p : products) {
            System.out.println("Product: " + p.getName() +
                    " | Price: " + p.getPrice());
        }

        System.out.println("Total Cost = " + calculateTotalCost());
    }
}


public class scenerio1{

    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();

      
        Product p1 = new Product("Laptop", 60000);
        Product p2 = new Product("Mouse", 500);
        Product p3 = new Product("Keyboard", 1500);

        
        cart.addProduct(p1);
        cart.addProduct(p2);
        cart.addProduct(p3);

    
        cart.displayCart();

       
        cart.removeProduct("Mouse");

       
        cart.displayCart();

       
        double total = cart.calculateTotalCost();
        System.out.println("\nFinal Total Cost = " + total);
    }
}
