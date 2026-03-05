 /**
 * Write a description of class SweetPie here.
 *
 * @author (Clarissa Dias 50821024)
 * @version (2025/07/19)
 */

public class SweetPie extends Pies
{
    public static final double MEDIUM = 1.5;// because medium is 50% more than small
    public static final double LARGE = 2.0; // because larges are 2 times larger than small
    public static final double PRICECREAM = 25.00;
    boolean hasCream; // boolean, stores whether the user wants cream or not 
    
    //default constructer
    public SweetPie()
    {
        
    }
    
    //paramterized constructer
    public SweetPie(boolean hasCream, String namePie, String size, double price,double calories)
    {
        super(namePie,size,price,calories);
        this.hasCream = hasCream;
    }
    
    //getter methods
    //name is isCream because its returning a boolean
    public boolean isCream()
    {
        return hasCream;
    }
    
    //setter methods
    
    public void setCream(boolean hasCream)
    {
        this.hasCream = hasCream;
    }
    
    
    public double calculateCalorie()
    {
        //same with price create a local variable so calories isnt directly changed
        //if the method is called more than once
        double totalCalories = calories;
        if (hasCream)
        {
            totalCalories = totalCalories + 50;
        }
        
        if (size.equalsIgnoreCase("small"))
        {
            return totalCalories;
        }else if (size.equalsIgnoreCase("Medium"))
        {
            return totalCalories * MEDIUM;
        }else
        {
            return totalCalories * LARGE;
        }
    }
    
    @Override
    public String toString()
    {
        String cream;
        double total = 0.0,costCream = 0.0;
        
        //make local varieble because calling the implicit tostring after explicit 
        //changed the value of the price
        double priceOrder = price;
        if (size.equalsIgnoreCase("Medium"))
        {
            priceOrder = priceOrder * MEDIUM;
        }else if(size.equalsIgnoreCase("Large"))
        {
            priceOrder = priceOrder * LARGE;
        }
    
        if (hasCream)
        {
            cream = "YES";
            costCream = PRICECREAM;
        }
        else
        {
            cream = "NO";
        }
        total = priceOrder + costCream;
        //if user chooses small medium or large:
    
        
        //the tostring will display the reciept of the pie ordered
        return "Pie name: " + namePie + "\nSize: " + size + "\nPrice: R"
        + priceOrder + "\nContains Cream: " + cream 
        + "\nPrice of extra: Cream R" + costCream + "\nYou owe: R" + total;
    }
}
