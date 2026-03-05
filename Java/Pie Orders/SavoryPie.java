
/**
 * Write a description of class SavoryPie here.
 *
 * @author (Clarissa Dias 50821024)
 * @version (2025/07/19)
 */
public class SavoryPie extends Pies
{
    public static final double MEDIUM = 1.5;// because medium is 50% more than small
    public static final double LARGE = 2.0; // because larges are 2 times larger than small
    public static final double PRICECHIPS = 35.00;
    boolean hasChips;// bolean stores if user wants chips with their savory pie
    
    //default constructer
    public SavoryPie()
    {
        
    }
    
    //paramterized constructer
    public SavoryPie( boolean hasChips, String namePie, String size, double price,double calories)
    {
        super(namePie,size,price,calories);
        this.hasChips = hasChips;
    }
    
    //getter methods
    public boolean hasChips()
    {
        return hasChips;
    }
    
    //setter methods
    public void setHasChips(boolean hasChips)
    {
        this.hasChips = hasChips;
    }
    
    public double calculateCalorie()
    {
        //create a local variable so calories isnt directly changed when method is called
        double totalCalories = calories;
        if (hasChips)
        {
            totalCalories = totalCalories + 250;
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
        String chips;
        double total =0.0, priceChips = 0.0;
        //make local varieble because calling the implicit tostring after explicit 
        //changed the value of the price
        //therefore making the variable local wont directly change price and lead to inconsitincies
        double priceOrder = price;
        if (size.equalsIgnoreCase("Medium"))
        {
            priceOrder = priceOrder * MEDIUM;
        }else if(size.equalsIgnoreCase("Large"))
        {
            priceOrder = priceOrder * LARGE;
        }

    
        if (hasChips)
        {
            chips= "YES";
            priceChips = PRICECHIPS;
        }
        else
        {
            chips= "NO";
        }
        total = priceOrder + priceChips;
        
                
        //the tostring will display the reciept of the pie ordered
        return "Pie name: " + namePie + "\nSize: " + size + "\nPrice: R"+ priceOrder 
        + "\nContains Chips: " + chips
        + "\nPrice of extra: Chips R" + priceChips + "\nYou owe: R" + total;
    }
}
