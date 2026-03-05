/*
 * CMPG211
Group Assignment
Due – 26 April 2025
Members
Zoe Claassens – 50959042
WJ King – 51569655
Clarissa Dias – 50821024
Catherine Masu - 50441574
Elisca Gerber - 24119172

 */
public abstract class Property implements Propable
{
    // declaring instance variables
    private String renterName;
    private String cellNumber;
    private int rentMonths;
    
    // default constructor
    public Property() 
    {
        
    }
    
    // parimitised constructor
    public Property (String renterName, String cellNumber, int rentMonths)
    {
        this.renterName = renterName;
        this.cellNumber = cellNumber;
        this.rentMonths = rentMonths;
    }
    
    // creating getters
    public String getRenterName() 
    {
        return renterName;
    }
    
    public String getCellNumber() 
    {
        return cellNumber;
    }
    
    public int getRentMonths() 
    {
        return rentMonths;
    }
    
    // Override toString method to print a report residential and busness property
    @Override
    public String toString() 
    {
        String str = String.format("%-12s %-12s %-12d", renterName, cellNumber, rentMonths);
        return str;
    }
}
