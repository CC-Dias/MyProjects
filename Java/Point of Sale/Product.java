
public class Product
{
    int id;
    String name;
    String category;
    int price;
    String quantity;
    
    public Sales newSales;
    
    public Product (int id, String name, String category, int price, String quantity, Sales newSales) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.newSales = newSales;
    }
    
    public void add() {
        System.out.println("The product " + name + " has been added.");
    }
    
    public void update(int updatePrice, String updateQuantity) {
        this.price = updatePrice;
        this.quantity = updateQuantity;
        System.out.println("The product " + name + " has been updated.");
    }
    
    public void remove() {
        System.out.println("Product " + name + " has been removed.");
    }
}
