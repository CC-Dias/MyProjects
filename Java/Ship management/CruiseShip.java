
/**
 * Write a description of class CruiseShip here.
 *
 * @author (Clarissa Dias 50821024)
 * @version (2025/03/22)
 */
public class CruiseShip extends Ship
{
    //static belongs to the class and is commonly used for counters
    private static int objectCount =0;
    int MaxPassengers;
    
    //default constructor so objectis filled 
    public CruiseShip()
    {
        super();
        this.MaxPassengers = 0;
        //because static field belongs to class and not object you dont need
        //to construct it
        objectCount++;
    }
    
    //parametized constructor
    public CruiseShip(String name, int yearBuilt, int MaxPassengers)
    {
        super(name,yearBuilt);
        this.MaxPassengers = MaxPassengers;
        setPassengers(MaxPassengers);
        objectCount++;
        
    }
    
    //getters
    public int getPassengers()
    {
        return MaxPassengers;
    }
    
    //setters
    public void setPassengers(int passengers)
    {
        if (passengers > 0)
        {
            this.MaxPassengers = passengers; 
        }
        else
        {
            System.out.println("Passengers invalid,enter correct number");
        }
        
        
    }
    
    public static int getNumCruiseShips()
    {
        return objectCount;
    }
    
    @Override
    public String toString()
    {
        return "Cruise ship: " + GetShipName() + " carries a maximum of " 
        + getPassengers(); 
    }
    
    
}
