
/**
 * Write a description of class CargoShip here.
 *
 * @author (Clarissa Dias 50821024)
 * @version (2025/03/22)
 */
public class CargoShip extends Ship
{
    int cargoCapacity;
    private static int countObjects;
    
    //default constructor
    public CargoShip()
    {
        super();
        this.cargoCapacity = 0;
        countObjects++;
    }
    
    //parameterized constructor
    public CargoShip(String name, int yearBuilt,int cargoCapacity)
    {
        super(name,yearBuilt);
        this.cargoCapacity = cargoCapacity;
        setCargoCapacity(cargoCapacity);
        countObjects++;
    }
    
    //getters
    public int getCapacity()
    {
        return cargoCapacity;
    }
    
    //setters
    public void setCargoCapacity(int Capacity)
    {
        if (Capacity > 0)
        {
           this.cargoCapacity = Capacity; 
        }
        else
        {
            System.out.println("Wrong input entered");
        }
    }
    
    //to string
    @Override
    public String toString()
    {
        return "Cargo Ship: " + GetShipName() + " has a cargo capacity of: "
        + getCapacity();
    }
    
    public static int getNumCargoShips()
    {
        return countObjects;
    }
    
}
