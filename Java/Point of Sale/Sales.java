import java.util.Date;

public class Sales
{
    public int id;
    public String customerName;
    public String clerkName;
    public String productName;
    public int payment;
    public int totalSales;
    public Date date;
    
    public Customer customer;
    public Product product;
    
    public Sales(int id, String customerName, String clerkName, String productName, int payment, int totalSales, Date date) {
        this.id = id;
        this.customerName = customerName;
        this.clerkName = clerkName;
        this.productName = productName;
        this.payment = payment;
        this.totalSales = totalSales;
        this.date = date;
        
    }
    
    public void save() {
        System.out.println("Sales has been saved.");
    }
    
    public void recordSales() {
        System.out.println("Sales recorded:");
        System.out.println("Product recorded: " + productName);
        System.out.println("Total recorded: " + totalSales);
    }
}
