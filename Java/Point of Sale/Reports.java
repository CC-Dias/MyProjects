import java.util.Date;
/**
 * Write a description of class Reports here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Reports
{
    public int id;
    public String sales;
    public Date date;
    public int totalExpense;
    public int totalRevenue;
    
    // Aggregation relationship between Sales and Reports
    public Sales newSales;
    
    public Reports(int id, String sales, Date date, int totalExpense, int totalRevenue, Sales newSales) {
        this.id = id;
        this.sales = sales;
        this.date = date;
        this.totalExpense = totalExpense;
        this.totalRevenue = totalRevenue;
        this.newSales = newSales;
    }
    
    // Uses the data from the Sales class based on the aggregation relationship
    public void update() {
        System.out.println("Sales recorded:");
        System.out.println("Customer name: " + newSales.customerName);
        System.out.println("Item: " + newSales.productName);
        System.out.println("Total Sales: " + newSales.totalSales);
    }

}
