

public class SalesClerk extends Admin
{
    public String jobTitle;
    
    public SalesClerk(int id, String name, String username, String password, String jobTitle) {
        super(id, name, username, password);
        this.jobTitle = jobTitle;
    }
    
    public void calculateSales() {
        System.out.println("Sales done by " + name);
    }
}
