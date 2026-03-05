
public class BussProperty extends Property
{
    // declaring instance variables
    private int squareMeters;
    
    // default constructor
    public BussProperty() 
    {
    }
    
    // parimitised constructor
    public BussProperty(String renterName, String cellNumber, int rentMonths, int squareMeters)
    {
        super(renterName, cellNumber, rentMonths);
        this.squareMeters = squareMeters;
    }
    
    // creating getters to get value
    public int getSquareMeters() 
    {
        return squareMeters;
    }
    
    // Calculate the rent
    public double calcMonthRent() 
    {
        double amount = squareMeters * 250.0;
        return amount;
    }
    
    // calculate insurace
    public double calcMonthInsurance() 
    {
        double insurance = calcMonthRent() * 0.1;
        return insurance;
    }
    
    // Overriding the toString method to print a report for the business property
    @Override
    public String toString()
    {
        String str = String.format("%s %-12d R%-12.2f R%-12.2f", super.toString(), squareMeters, calcMonthInsurance(), calcMonthRent());
        return str;
    }
}
