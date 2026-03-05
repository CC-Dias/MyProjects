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

import java.util.ArrayList;
import java.util.Scanner;
public class testProperty
{
    public static void main(String[] args)
    {
        // Array list of class probable
        ArrayList <Propable> arrProperty = new <Propable> ArrayList();
        
        Scanner values = new Scanner(System.in);
        Scanner inputValues = new Scanner(System.in);
        
        // Create a FileClass object 
        FileClass file = new FileClass();
        
        // Read property data from the file "properties.txt" and populate arrProperty list
        file.readFile("properties.txt");
        // Get the ArrayList populated by readFile()
        arrProperty = file.getArray();
        
        // display the properties being used
        displayResProperty(arrProperty);
        displayBusProperty(arrProperty);
        
        // Write townhouse information to a file
        System.out.println("\nWriting townhouse information to file");
        file.writeTownHToFile();
        System.out.println("\nDone");
    }
    
    // display residential properties
    public static void displayResProperty(ArrayList arrProperty)
    {
        System.out.println("Residential Properties");
        System.out.printf("%-12s %-12s %-12s %-12s %-12s %-12s %-12s\n","Name", "Cell num", "Months", "Type", "Beds", "Baths", "Rent(pm)");
    
        for (int k = 0; k < arrProperty.size(); k++)
        {
            Propable property = (Propable)arrProperty.get(k);
            if (property instanceof ResProperty)
            {
                ResProperty prop = (ResProperty)arrProperty.get(k);
                // Use toString() to display residential property info
                System.out.println(prop.toString());
            }
        }
    }
    
    public static void displayBusProperty(ArrayList arrProperty)
    {
        System.out.println("\nBusiness Properties");
        System.out.printf("%-12s %-12s %-12s %-12s %-12s %-12s\n","Name", "Cell num", "Months", "Size", "Insurance", "Rent(pm)");
        
        for (int k = 0; k < arrProperty.size(); k++)
        {
            Propable property = (Propable)arrProperty.get(k);
            if (property instanceof BussProperty)
            {
               BussProperty prop = (BussProperty)arrProperty.get(k);
               System.out.println(prop.toString());    
            }
        }
    }
}
