import java.util.ArrayList;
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

import java.util.Scanner;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.FileWriter;

public class FileClass
{
    // create array list of ttype propable
    ArrayList <Propable> arrProperty = new <Propable> ArrayList();
    
    public void readFile(String fileName)
    {
        try {
            Scanner reader = new Scanner(new FileReader(fileName));
            
            // Read each line of the file
            while (reader.hasNext()) 
            {
                String line = reader.nextLine();
                
                // Split the line using '#'
                String[] info = line.split("#");
                
                // determines property type 'R' for residential, 'B' for business
                char property = info[0].charAt(0);
                String renterName = info[1];
                String cellNumber = info[2];
                int rentMonths = Integer.parseInt(info[3]);
                
                // create and add ress property to list
                if (property == 'R') 
                {
                    char typeProp = info[4].charAt(0);
                    int bedroom = Integer.parseInt(info[5]);
                    int bathroom = Integer.parseInt(info[6]);
                    
                    ResProperty res = new ResProperty(renterName, cellNumber, rentMonths, typeProp, bedroom, bathroom);
                    arrProperty.add((Propable)res);
                } 
                // create and add business property to list
                else if (property == 'B')
                {
                    int squareMeters = Integer.parseInt(info[4]);
                    BussProperty bus = new BussProperty(renterName, cellNumber, rentMonths, squareMeters);
                    arrProperty.add((Propable)bus);
                }
            }
            
            // close file reader
            reader.close();
        } 
        catch (Exception ex) 
        {
            
        }
    }
    
    public void writeTownHToFile()
    {
        try
        {
            PrintWriter writeFile = new PrintWriter(new FileWriter("townhouse.txt"));
            
            // Write headers for the file
            writeFile.printf("Townhouses\n");
            writeFile.printf("%-15s %-15s %-10s %-8s %-8s %-12s %-10s\n","Name", "Cell num", "Months", "Type", "Beds", "Baths", "Rent(pm)" );
            
            // Loop the property list
            for (int k = 0; k < arrProperty.size(); k++)
            {
                Propable prop = arrProperty.get(k);
                
                // Check if property is residential
                if (prop instanceof ResProperty)
                {
                    // Write file only if it's a townhouse
                    ResProperty resProp = (ResProperty)prop;   
                    if (resProp.getTypeProp() == 'T')
                    {
                        writeFile.println(resProp.toString());
                        
                    }
                }
                // Close file writer
                writeFile.close();
            }
        }
        catch (Exception ex)
        {
            System.out.println("There was an error.");    
        }
    }
    
     // Method to return the populated list of property objects
    public ArrayList getArray()
    {
        return arrProperty;
    }
}
