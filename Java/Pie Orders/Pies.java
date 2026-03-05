
/**
 * Write a description of class Pies here.
 *
 * @author (Clarissa Dias 50821024)
 * @version (2025/07/19)
 */
public abstract class Pies
{
    String namePie; //name of pie
    String size; // large, medium or small
    double price,calories; //calories of small(base) pies
    // default constructor
    public Pies()
    {
        
    }
    
    //parameterized constructors
    public Pies(String namePie, String size, double price,double calories)
    {
        this.namePie = namePie;
        this.size = size;
        this.price = price;
        this.calories = calories;
    }
    
    //getter methods
    public String getNamePie()
    {
        return namePie;
    }
    
    public String getSize()
    {
        return size;
    }
    
    public double getPrice()
    {
        return price;
    }
    
    public double getCalories()
    {
        return calories;
    }
    
    //setter methods
    public void setNamePie(String namePie)
    {
        this.namePie = namePie;
    }
    
    public void setSizePie(String size)
    {
        this.size = size;
    }
    
    public void setPrice(double price)
    {
        this.price = price;
    }
    
    public void setCalories(double calories)
    {
        this.calories = calories;
    }
    
    //abstract methods
    //abstract method that will be used to calculate the total amount of calories
    //for both savoury and sweet pies
    public abstract double calculateCalorie();
    
    //toString method to display the order of pies
    @Override
    public String toString()
    {
        //the tostring will display the reciept of the pie ordered
        return "Pie name: " + namePie + "\nSize: " + size + "\nPrice: R"+ price;
    }
}
