/**
 * Write a description of class testOrder here.
 * @author (Clarissa Dias 50821024)
 * @version (2025/07/19)
 */
import java.util.Scanner;

public class testOrder
{
    public static void main(String[] args)
    {
        boolean hascream = true;
        boolean hasChips = true;
        //string that holds list of sweet pies to choose from
        //+ array hold calories for a small pie + array hold calories for small sweet pies
        String[] arrSweetPie = {"Apple crumple","Banana soufle","Cherry delight","Pecan"};
        double[] arrSweetCal = {250,300,260,400};
        double[] arrPriceSweet = {30,32.5,35.99,42.50};
        //string arrys that holds a list of savory pies to choose from
        //+ array hold calories for a small pie + array for calories of small savory pies
        String[] arrSaltPie = {"Beef and onion","Chicken mushroom","Steak and kidney","Cornish"};
        double[] arrSaltCal= {400,350,450,500};
        double[] arrPriceSavory = {33.00,35.00,37.00,40.00};
        
        //heading
        System.out.print("\nWelcome to our Bakery");
        Scanner input = new Scanner(System.in);
        String purchase,type;
        int choice;
        
        System.out.print("\nWould you like a sweet or savory pie? (sweet/savory): ");
        type = input.nextLine();
        //depending on user decision a pie object is created based on their choice
        //calories are calculated and explicit and implicit tostring are displayed
        if (type.equalsIgnoreCase("sweet"))
        {
            System.out.println("\n----------Sweet Pie Menu----------");
            System.out.printf("%-30s %-12s %-12s %-12s","Pie name: ","Small","Medium","Large");
            System.out.println("\n----------------------------------");
            //display the menu for sweet pies
            for(int k = 0; k < arrSweetPie.length;k++)
            {
             System.out.printf("%d. %-27s R%-12.2f R%-12.2f R%-12.2f%n",k+1
             ,arrSweetPie[k]
             ,arrPriceSweet[k]
             ,arrPriceSweet[k]*SweetPie.MEDIUM
             ,arrPriceSweet[k]*SweetPie.LARGE);
            }
            System.out.println("----------------------------------");
            System.out.printf("%-30s %-10.2f","Side dish: Whipped Cream: R",SweetPie.PRICECREAM);
            
            System.out.println("\nChoose the number of the pie you would like: ");
            choice = input.nextInt();
            input.nextLine();
            System.out.print("\nWould you like a side of Whipped cream (yes/no)");
            String cream = input.nextLine();
            
            if (cream.equalsIgnoreCase("yes"))
            {
                hascream = true;
            }else if (cream.equalsIgnoreCase("no"))
            {
                hascream = false;
            }
            System.out.print("Enter the size(small/medium/large)");
            String sizeSweet = input.nextLine();
            
            Pies pie;
            switch (choice)
            {
                case 1: case 2:case 3: case 4:
                    pie = new SweetPie(hascream,arrSweetPie[choice -1],sizeSweet
                    ,arrPriceSweet[choice-1],arrSweetCal[choice-1]);
                    System.out.println("\nExplicit toString(): ");
                    System.out.println(pie.toString());
                    System.out.println("Total calories are: "+pie.calculateCalorie());
                    System.out.println("\nImplicit toString(): ");
                    System.out.println(pie);
                    break;
                default:
                    System.out.println("Invalid choice, enter numbers 1,2,3 or 4");
            }
        }else if(type.equalsIgnoreCase("savory"))
        {
            System.out.println("----------Savory Pie Menu----------");
            System.out.printf("%-30s %-12s %-12s %-12s","Pie name: ","Small","Medium","Large");
            System.out.println("----------------------------------");
            //menu for savory pies
            for(int k = 0; k < arrSaltPie.length;k++)
            {
             System.out.printf("%d. %-27s R%-12.2f R%-12.2f R%-12.2f%n",k+1
             ,arrSaltPie[k]
             ,arrPriceSavory[k]
             ,arrPriceSavory[k]*SavoryPie.MEDIUM
             ,arrPriceSavory[k]*SavoryPie.LARGE);
            }
            System.out.println("----------------------------------");
            System.out.printf("%-20s %-10.2f","Side dish: Plate of Chips: R",SavoryPie.PRICECHIPS);
            
            System.out.println("\nChoose the number of the pie you would like: ");
            int choice2 = input.nextInt();
            input.nextLine();
            System.out.print("\nWould you like a side of Chips (yes/no)");
            String chips = input.nextLine();
            
            if (chips.equalsIgnoreCase("yes"))
            {
                hasChips = true;
            }else if (chips.equalsIgnoreCase("no"))
            {
                hasChips = false;
            }
            System.out.print("\nEnter the size(small/medium/large)");
            String sizeSalt = input.nextLine();
            
            Pies pie;
            switch (choice2)
            {
               case 1:case 2:case 3: case 4:
               pie = new SavoryPie(hasChips,arrSaltPie[choice2 -1],sizeSalt
                    ,arrPriceSavory[choice2-1],arrSaltCal[choice2-1]);
                    System.out.println("\nExplicit toString(): ");
                    System.out.println(pie.toString());
                    System.out.println("Total calories are: "+pie.calculateCalorie());
                    System.out.println("\nImplicit toString(): ");
                    System.out.println(pie);
               break;
                default:
                    System.out.println("Invalid choice, enter numbers 1,2,3 or 4");
            }
        }
        

    }
    
    
}
