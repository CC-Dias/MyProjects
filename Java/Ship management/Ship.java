
/**
 * Write a description of class Ship here.
 *
 * @author (Clarissa Dias 50821024)
 * @version (2025/03/22)
 */
public class Ship
{
    String NameShip;
    int YearBuilt ;
    
    //the default constructor , doent have parameters
    //by using the default constructor it makes sure that the object always has
    //data even if no data is entered
    public Ship()
    {
        this.NameShip = "";
        this.YearBuilt = 0;
    }
    
    //constructor with parameters
    public Ship(String NameShip, int YearBuilt)
    {
        this.NameShip = NameShip;
        this.YearBuilt = YearBuilt;
    }
    
    //getter methods for name and year the ship was built
    
    public String GetShipName()
    {
        return NameShip;
    }
    
    public int GetYearBuilt()
    {
        return YearBuilt;
    }
    
    //setter methods for name and year ship was built
    //
    public void setName(String NameShip)
    {
        this.NameShip = NameShip;
    }
    
    public void setYearBuilt(int YearBuilt)
    {
        this.YearBuilt = YearBuilt;
    }
    
    @Override
    public String toString()
    {
         return "Ship name: " + NameShip + " was built in the year: " 
        + YearBuilt;
        
       
    }
    
    
    
}
