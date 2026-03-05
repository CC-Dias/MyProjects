
/**
 * Write a description of class testShip here.
 *
 * @author (Clarissa Dias 50821024)
 * @version 23/03/2025)
 */
import java.util.Scanner;
public class testShip
{
    //create a constant of 15
    public static final int MAX = 15;
    
    
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        //create an array to store ships
        int numShips =0;
        Ship[] arrShips = new Ship[MAX];
        
        numShips = fillArrayShips(arrShips);
        
        displayArray(arrShips,numShips);
        
        System.out.println("Enter the number of tons of cargo to be carried: ");
        int tons = input.nextInt();
        
        checkCapacity(arrShips,numShips, tons);
        
    }
    
    //creae a method that will fill the ships array of type Ship
    public static int fillArrayShips(Ship[] arrShips)
    {
        Scanner input = new Scanner(System.in);
        //the user eeds to pick cargo or cruise ship
        int numShips =0;
        
        
     while (numShips < MAX)
        {
        System.out.println("Enter 1.(Cruise ship) or 2.(Cargo ship)");
        int choice = input.nextInt();
        
        if (choice != 1 && choice != 2)
        {
            System.out.println("Wrong choice.Choose option 1 or 2");
            choice = input.nextInt();
        }
        input.nextLine();
        
        if (choice == 1)
        {
            //name
            System.out.println("Enter the name of the Cruise ship");
            String name = input.nextLine();
            //year
            System.out.println("Enter the year it was built");
            int year = input.nextInt();
            //passengers
            System.out.println("Enter the max Passengers the ship can carry: ");
            int passengers = input.nextInt();
            
            
            arrShips[numShips] = new CruiseShip(name,year,passengers);
            
        }else
        {
            //name
            System.out.println("Enter the name of the Cargo ship");
            String name = input.nextLine();
            //year
            System.out.println("Enter the year it was built");
            int year = input.nextInt();
            //passengers
            System.out.println("Enter the max capacity the ship can carry: ");
            int capacity = input.nextInt();
            
            
            arrShips[numShips] = new CargoShip(name,year,capacity);
            
        }
        
        numShips++;
        
       }
       return numShips;
    }
    
    //method to display the array of ships 
    //and number of cruize and cargo ships
    public static void displayArray(Ship[] arrShips, int NumShips)
    {
        System.out.println("\n===================List of Ships===================");
        for (int i = 0; i < NumShips ; i++)
        {
            System.out.println((i + 1) +". " + arrShips[i].toString());
        }
        
        System.out.println("The number of Cruise ships is: " + CruiseShip.getNumCruiseShips());
        System.out.println("The number of Cargo ships is: " + CargoShip.getNumCargoShips());
    }
    
    //static method to check the capacity
    public static void checkCapacity(Ship[] arrShips,int numShips, int capacity)
    {
        System.out.println("\nlist of ships that fit capacity specifications");
        boolean ShipExists = false;// to see if there is ship that carrys load
            //instance of checks if ship in array is a cargoShip 
        for (int k =0; k < numShips; k++)
        {

            if ( arrShips[k] instanceof CargoShip )
            {
                //beacuse array is of type ships and an carry diff onjects
                //like cargo ships and cruise ships we must type cast it to type 
                //cargo so we can use the methods from CargoShip
                
                //create new variable of type CargoShip and cast arrShip[i]
                //to cargoShip
                CargoShip ship = (CargoShip) arrShips[k];
                //now can use cargoship methods
                if (ship.getCapacity() >= capacity)
                {
                    System.out.println(ship.toString());
                    ShipExists = true;
                }
            }
        }
            //if ship doesnt exist
            if(!ShipExists)
            {
                System.out.println("The is no ship that can carry te load");
            }
        
    }
}
