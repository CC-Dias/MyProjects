import java.util.Date;
import java.util.Scanner;
/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main (String[] args) {
        Admin admin = new Admin(1, "Russel Hobbs", "russelhobbs", "password123");
        admin.add();
        admin.validatePassword("password123");
        
        Scanner input = new Scanner(System.in);
        System.out.print("Do you want to update the password? (Y/N): ");
        String response = input.nextLine();
        if (response.equalsIgnoreCase("Y")) {
            System.out.print("Enter new password: ");
            String newPassword = input.nextLine();
            admin.update(newPassword);
            }
        
        
                        
        Sales sale = new Sales(102, customer.name, "Russel Hobbs", product.name, 30, 60, new Date());
        sale.save();
        sale.recordSales();
        
        Product product = new Product(101, "Bread", "Food", 14, "50", sales);
        product.add();
        product.update(15, "45");
        product.remove();
        
        Customer customer = new Customer("A100", "Abby Jacobs", "078 915 6547");
        customer.add();
        customer.inquire(product);
        customer.purchase(product, 2);
        
        Reports report = new Reports(1, "Sale #1", new Date(), 1000, 2000, sale);
        report.update("Sale #2", 1200, 2000);
        
        SalesClerk clerk = new SalesClerk("Sales Manager");
        clerk.calculateSales();
    }
}
