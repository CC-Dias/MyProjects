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

public class ResProperty extends Property
{
    // declaring instance variables
    private char typeProp;
    private int bedroom;
    private int bathroom;
    private int garage;
    
    // default constructor
    public ResProperty() 
    {
        
    }
    
    // parimitised constructor
    public ResProperty(String renterName, String cellNumber, int rentMonths, char typeProp, int bedroom, int bathroom) 
    {
        super(renterName, cellNumber, rentMonths);
        this.typeProp = typeProp;
        this.bedroom = bedroom;
        this.bathroom = bathroom;
        this.garage = garage;
    }
    
    // creating getters
    public char getTypeProp() 
    {
        return typeProp;
    }
    
    public int getBedroomNum() 
    {
        return bedroom;
    }
    
    public int getBathroomNum() 
    {
        return bathroom;
    }
    
    public int getGarageNum() 
    {
        return garage;
    }
    
    // method to calculate the months rent based on the type of property
    public double calcMonthRent() 
    {
        double amount = 0;
        
        // case statement validates 
        switch (typeProp) 
        {
            case 'F':
                amount = 8000 + (500 * bedroom);
                break;
            case 'T':
                amount = 15000 + (1000 * bedroom);
                break;
            case 'H':
                amount = 12000 + (800 * bedroom);
                break;
        }
        
        return amount;
    }
    
    // Override toString method to print a report residential and busness property
    @Override
    public String toString()
    {
        String str = String.format("%s %-12s %-12d %-12d R%-12.2f", super.toString(), typeProp, bedroom, bathroom, calcMonthRent());
        return str;
    }
}
