import java.util.Scanner;

public class Customer
{
    String id;
    String name;
    String contactAdd;
    
    public Customer(String id, String name, String contactAdd) {
        this.id = id;
        this.name = name;
        this.contactAdd = contactAdd;
    }
    
    public void add() {
        System.out.println("Customer has been added.");
    }
    
    public void inquire(Product product) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your inquiry: ");
        String inquiry = scanner.nextLine();
        
        if (product != null) {
            System.out.println("Product details:");
            System.out.println("Name: " + product.name);
            System.out.println("Price: " + product.price);
        } else {
            System.out.println("No product found.");
        }       
    }
    
    public void purchase(Product product, int quantity) {
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }
        
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }
        
        System.out.println("Purchase made: ");
        System.out.println("Customer " + name + " purchased " + quantity + " " + product.name);
        
    }
}
