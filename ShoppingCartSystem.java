import java.util.*;
class Product {
    int id;
    String name;
    double price;
    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}
public class ShoppingCartSystem {
	static ArrayList<Product> productList = new ArrayList<>();
    static HashMap<Integer, Integer> cart = new HashMap<>(); 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        productList.add(new Product(1, "Laptop", 50000));
        productList.add(new Product(2, "Mobile", 20000));
        productList.add(new Product(3, "Headphones", 2000));
        productList.add(new Product(4, "Keyboard", 1500));
        do {
            System.out.println("\n===== ONLINE SHOPPING CART =====");
            System.out.println("1. View Products");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Calculate Total Price");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    viewProducts();
                    break;
                case 2:
                    System.out.print("Enter Product ID to add: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    addToCart(id, qty);
                    break;
                case 3:
                    viewCart();
                    break;
                case 4:
                    calculateTotal();
                    break;
                case 5:
                    System.out.println("Thank you for shopping!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
        sc.close();
    }
    static void viewProducts() {
        System.out.println("\nAvailable Products:");
        for (Product p : productList) {
            System.out.println(p.id + " - " + p.name + " - ₹" + p.price);
        }
    }
    static void addToCart(int id, int qty) {
        boolean found = false;
        for (Product p : productList) {
            if (p.id == id) {
                cart.put(id, cart.getOrDefault(id, 0) + qty);
                System.out.println(p.name + " added to cart!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Product not found!");
        }
    }
    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("\nCart is empty!");
            return;
        }
        System.out.println("\nYour Cart:");
        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product p = getProductById(entry.getKey());
            int qty = entry.getValue();
            System.out.println(p.name + " | Quantity: " + qty + " | Price: ₹" + p.price);
        }
    }
    static void calculateTotal() {
        double total = 0;
        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product p = getProductById(entry.getKey());
            int qty = entry.getValue();
            total += p.price * qty;
        }
        System.out.println("\nTotal Price: ₹" + total);
    }
    static Product getProductById(int id) {
        for (Product p : productList) {
            if (p.id == id) return p;
        }
        return null;
    }
}

