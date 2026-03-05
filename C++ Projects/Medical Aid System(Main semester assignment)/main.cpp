#include <iostream>
#include <fstream>//fstream is included for file handling
#include <memory>// included so that i am able to use smart pointers
#include <time.h>//included to seed the random numbers
#include <stdlib.h>
#include <iomanip>// use setw() and to use setprecision()
#include <limits>// to use numeric_limits when validating

using namespace std;

// the class that contains all the functions and variables
//needed to manage members in a medical Aid
 class MedicalAid
 {
     public:

     //struct is used to Group together info
     //of each member to easily manipulate
     //once added to an array of type MemInfo
     struct MemInfo
     {
         string name;
         string ID;
         string surname;
         char Option;
     };


     void AddMembers(string filename, int& counter, unique_ptr<MemInfo[]>& arrMem)
     {
         //using object of type MemInfo to save user information
         //to add to the textfile
         MemInfo member;

         //This will be used to validate if the member
         //has their own medical aid
         //or if they are part of a family plan
         string isFamilyPlan;
         bool isDuplicate = false;

         //Asks the user if the member is part of family plan
         //based on input, it will determine whether they enter
         //a shared family id or they get a random id

         cout << "Is the member entering into a family plan? (true/false): ";
         cin >> isFamilyPlan;


         //for loop is used to make all the characters in the users
         //answer capital
             for (int j = 0; j < isFamilyPlan.length();j++)
             {
                 isFamilyPlan[j] = toupper(isFamilyPlan[j]);

             }//end of for loop


         //this is used as input validation in case the user enters
         //anything but true or false
         while(isFamilyPlan != "TRUE" && isFamilyPlan != "FALSE")
         {

             cout << "Invalid input! Please enter true or false: ";
             cin >> isFamilyPlan;

             for (int j = 0; j < isFamilyPlan.length();j++)
             {
                 isFamilyPlan[j] = toupper(isFamilyPlan[j]);

             }//end of inner for loop

         }//end of if


         //get members name
         cout << "Enter the name of the member: ";
         cin >> member.name;

         //get members surname
         cout << "Enter the surname of the member: ";
         cin >> member.surname;

         // if statement to test if the member is part of a family plan
         //if not they get a random generated id

         srand(time(0));// seed the random number


         // becuase true or false were capitalized
         //the user can make a mistake such as TrUe or TRUE
         //and their answer will still be accepted
         if (isFamilyPlan == "TRUE")
         {
             //if the member is apart of a family plan they have to enter the shared
             //id of the family members
             cout << "Enter the shared ID of the members (3 digits)";
             cin >> member.ID;

             //used to validate the users input
             while (cin.fail() || member.ID.length() != 3 )
             {
                 cin.clear();
                 cin.ignore(numeric_limits<streamsize>::max(),'\n');
                 cerr << "Incorrect input.Please enter a valid ID: ";
                 cin >> member.ID;
             }
         }
         else if (isFamilyPlan == "FALSE")
         {
             // lowest + rand() % (highest minus lowest + 1)
             // 900 - 100 + 1 = % 801 which will give random num between
             //[0, 800] but adding 100 in beggining will shift it to
             // [100,900]
             int randomNum = 100 + rand() % (900 - 100 +1);
             member.ID = to_string(randomNum);
             cout << "\nYour medical aid ID is : " << member.ID << endl;
             cout << "If you want to add a member under the same plan,their ID will also be : "
                  << member.ID;
         }//end of if statement


         //loop through array to see if the member already exists in the
         //system. If they are is duplicate will be set to true
         //and the user will get a message saying that member already exists
         for (int k = 0; k < counter; k++)
         {
             if (arrMem[k].ID == member.ID &&
                 arrMem[k].name == member.name &&
                 arrMem[k].surname == member.surname)
            {
                 //duplicate found in sytem
                 isDuplicate = true;
                 cout << "Member already exists in the medical aid system!" << endl;
             }//end of inner if statement
         }//end of for loop

         //if duplicate wasnt found it gets added to the textfile and the array which
         //will be popilated from the textfile before this function is called
         if (!isDuplicate)
         {
             cout << endl;
             cout << "\nWhich option does the member want (P for PLATINUM,S for SILVER or G for GOLD)?: ";
             cin >> member.Option;
             //capitalize the answer to make it easier to validate
             member.Option = toupper(member.Option);


              //makes sure that the user enters the appropraiate info
              //and that they entered the letters p,s or g
             while(cin.fail() || (member.Option != 'P' && member.Option != 'S' && member.Option != 'G'))
             {
                 cin.clear();
                 cin.ignore(numeric_limits<streamsize>::max(),'\n');
                 cout << "Invalid option.Please enter (P for PLATINUM,S for SILVER or G for GOLD): ";
                 cin >> member.Option;
                 member.Option = toupper(member.Option);

             }

             //this is the ofstream object for writing to the file
             ofstream outputFile;
             //open the file and add to the file instead of overwriting
             outputFile.open(filename,ios::app);



             if (outputFile.is_open())
             {
                 //writing memeber information into the textfile
                 outputFile << member.name << "," << member.surname
                            << "," << member.ID << "," << member.Option << endl;

                cout << "Member has been added to the system successfully" << endl;

                //closing the file
                outputFile.close();


                //copies all the fields of member into the array
                //arrMem[counter] = member;

                 arrMem[counter].name = member.name;
                 arrMem[counter].surname = member.surname;
                 arrMem[counter].ID = member.ID;
                 arrMem[counter].Option = member.Option;

                 counter++;


             }
             else
             {
                 cerr << "Error: the file could not be opened for writing." << endl;

             }//end of inner if statement

         }//outer if statement

     }// end of function AddMembers

     void ReadIntoArray(unique_ptr<MemInfo[]>& arrMem, int& counter, string filename)
     {
         //ifstream object is created so that you can read file
         ifstream inputFile;

         //variables that will hold the data
         //extracted from the textfile
         string name, surname, ID;
         char Option;
         //variable that hold the lines being read from the textfile
         string info;

         //openening the textfile for reading
         inputFile.open(filename);

         //to validate wether the textfile failed to open
         if (inputFile.fail())
         {
             cerr << "Error: Could not open the file to read." << endl;
         }
         else
         {
             //loops through textfile until the end of line is reached
             while (!inputFile.eof())
             {
                 //reading a line from the textfile into info
                 getline(inputFile, info);

                 int posCom1 = info.find(',');//looks for position of the first comma
                 int posCom2 = info.find(',',posCom1 + 1);//starts looking for next comma after
                 //the position of the first comma
                 int posCom3 = info.find(',',posCom2 + 1);//starts looking for the next comma
                 //fter the position of the 2nd comma

                 if (posCom1 != string::npos && posCom2 != string::npos && posCom3 != string::npos)
                 {
                     name = info.substr(0,posCom1);//starts from 0 to just before first comma
                     surname = info.substr(posCom1 + 1,posCom2 -posCom1 -1);//starts after the first
                     //comma and and calculates how many charcters it should copy
                     ID =  info.substr(posCom2 + 1, posCom3 -posCom2 -1);// starts after the second
                     //comma and the calculates how many characters it should copy
                     Option =  info.substr(posCom3 + 1)[0];

                     //the boolean is used to validate if there is duplicate in the array
                     //because if person added memmber to array and read that member again from the textfile
                     // the member would be in the array twice
                     bool isDuplicate = false;

                     //loops through array to see if duplicate
                     //if duplicate isDuplicate will be set to true
                     for (int k=0; k < counter; k++)
                     {
                         if (arrMem[k].ID == ID &&
                             arrMem[k].name == name &&
                             arrMem[k].surname == surname)
                         {
                             isDuplicate = true;
                         }
                     }

                     //no duplicate was found then it will be added to the array
                     if (!isDuplicate)
                     {
                         arrMem[counter].name = name;
                         arrMem[counter].surname = surname;
                         arrMem[counter].ID = ID;
                         arrMem[counter].Option= Option;//converst string you got from file into first character

                         counter++;


                     }//end of inner inner if statement



                 }//end of inner if statement



             }//end of while loop

             inputFile.close();
         }//end of outer if statement





     }//end of readIntoArray function

     void Coverage(unique_ptr<MemInfo[]>& arrMem,int& counter)
     {
         string ID,name,surname;
         double Medbill,coverage;

         cout << "\nEnter members name: ";
         cin >> name;

         cout << "Enter members surname: ";
         cin >> surname;

         cout << "Enter members ID: ";
         cin >> ID;

         //end of outer if statement
        //because original code showed member not found constantly im going to use boolean
        //so it only display once

        //boolean variable that will be set to true if the member
        //entered by the user is found
        //if not message will display
        bool found = false;



         for (int k = 0; k < counter; k++)
         {
             //if member is found ,found is et to treu
             if (arrMem[k].name == name &&
                arrMem[k].surname== surname &&
                arrMem[k].ID == ID)
             {
                 found = true;

                 cout << "\nEnter the medical bill: R";
                 cin >> Medbill;

                 //what the user entered will be validated
                 //and message will appear if they are wrong
                 while (cin.fail())
                 {
                     cin.clear();
                     cin.ignore(numeric_limits<streamsize>::max(),'\n');
                     cerr << "Invalid input, please enter how much you have been billed: ";
                     cin >> Medbill;
                 }

                 //calculates how much they owe based on
                 //the plans they chose when they joined
                 if (arrMem[k].Option == 'P')
                 {
                     coverage = 0.45 * Medbill;

                 }
                 else if (arrMem[k].Option == 'S')
                 {
                     coverage = 0.75 * Medbill;
                 }
                 else
                 {
                     coverage = Medbill;
                 }//end of inner if statement


                 //this will show the user how much they need to pay based on which plan they chose
                 // and how much the medical will cover
                 cout << "\nThe members option " <<  (arrMem[k].Option) << " will cover R" << fixed << setprecision(2)
                      << coverage << " Of the medical bill,  and the member will have to pay R" << fixed << setprecision(2)
                      << Medbill- coverage << " of the hospital bill." << endl;


             }


         }//end of for loop

         // if they werent found ,message will appear
         if (!found)
         {
             cout << "Member not in the system." << endl;
         }



     }//end of coverage of Payment function

     void GroupByFamily(unique_ptr<MemInfo[]>& arrMem, int& counter)
     {
         string ID;

         // the id is going to be used to search for all members
         //belonging to the same medical plan
         cout << "\nEnter the ID shared amongst family members: ";
         cin >> ID;

         //template of how the info is going to be displayed
         cout << "\nAll the members belonging to the medical aid with ID " << ID << " are: " << endl;
         cout << "=================================================" << endl;
         cout << left << setw(15) << "Name" << right << "|"
              <<left << setw(15) << "Surname" << right << "|"
              <<left << setw(5) << "ID" << right << "|"
              <<left << setw(10) << "Option" << right << "|" << endl;
         cout << "=================================================" << endl;

         //another boolean varible to be used when validating if there are any
         //members with the id that was given by user
         bool found = false;
         for (int k = 0; k < counter;k++)
         {
             //if id was found the boolean turns true and the mebers
             //are displayed
             if (arrMem[k].ID == ID)
             {
                 found = true;
                 cout << left << setw(15) <<arrMem[k].name << right << "|"
                      <<left << setw(15) << arrMem[k].surname << right << "|"
                      <<left << setw(5) <<  arrMem[k].ID << right << "|"
                      <<left << setw(10) << arrMem[k].Option  << right << "|" << endl;

             }//end of if statement


         }//end of for loop

         cout << "=================================================" << endl;

         //if the member with the id was not found then
         //error message will display
         if (!found)
         {
             cout << "No members with this ID was found." << endl;
         }
     }// end of GroupBy function

     void DisplayAll (unique_ptr<MemInfo[]>& arrMem, int& counter)
     {

         //template of how the info is going to be displayed
         cout << "\nAll the members belonging to the medical are: " << endl;
         cout << "=================================================" << endl;
         cout << left << setw(15) << "Name" << right << "|"
              <<left << setw(15) << "Surname" << right << "|"
              <<left << setw(5) << "ID" << right << "|"
              <<left << setw(10) << "Option" << right << "|" << endl;
         cout << "=================================================" << endl;

         //for loop displays all the members from the array
         for(int k=0; k < counter; k++)
         {
             cout << left << setw(15) <<arrMem[k].name << right << "|"
                  <<left << setw(15) << arrMem[k].surname << right << "|"
                  <<left << setw(5) <<  arrMem[k].ID << right << "|"
                  <<left << setw(10) << arrMem[k].Option  << right << "|" << endl;

         }//end of for loop

         cout << "=================================================" << endl;
     }//end of displayAll function


 };

int main()
{
     //make object member manager of type MedicalAid
     //this object will alow me to access functions and variables
     //within the class
    MedicalAid MemberManager;
    int option;
    int counter = 0;
    char again;

    const int MAX = 100;
    //creating a unique pointer that points to an array of type struct
    unique_ptr<MedicalAid::MemInfo[]> arrMem = make_unique<MedicalAid::MemInfo[]>(MAX);

    //reads all the info into the array so that when an option is chosen
    //that works with arrays the array has already been populated
    MemberManager.ReadIntoArray(arrMem,counter,"members.txt");

    bool CorrectOption =false;

    do
    {
        cout << "\nThe menu options are: " << endl;
        cout << "\n1.Add a member " << endl;
        cout << "2.View coverage of medical bill " << endl;
        cout << "3.Group members under the same plan" << endl;
        cout << "4.Display all members" << endl;

        cout << "Choose options (1-4): ";
        cin >> option;

       // to validate wether the user chose the correct option
        CorrectOption =false;

        //the switch statement handles the different options the user may pick
        //and based on those options, the functions will follow
        switch (option)
        {
            case 1:
                {
                    MemberManager.AddMembers("members.txt",counter,arrMem);
                    CorrectOption = true;
                    break;
                }
            case 2:
                {
                    MemberManager.Coverage(arrMem, counter);
                    CorrectOption = true;
                    break;
                }
            case 3:
                {
                    MemberManager.GroupByFamily(arrMem,counter);
                    CorrectOption = true;
                    break;
                }
            case 4:
                {
                    MemberManager.DisplayAll(arrMem,counter);
                    CorrectOption = true;
                    break;
                }
            default:
                {
                    cout << "\nYou entered the wrong number ,choose option (1-4): " << endl;
                    CorrectOption =false;
                }

        }//end of switch statement

        if (CorrectOption)
        {
            cout << "\nWould you like to continue (y/n): " ;
            cin >> again;
            again = toupper(again);

             if (again == 'N')
            {
                cout << "\nThank you for using our medical aid system."<<endl;
            }


        }//end of if statement
        else
        {
            //the user will be given the menu options again if they didnt choose
            //options (1 - 4)
            again = 'Y';
        }




    }//end of do
    while(toupper(again) == 'Y' || !CorrectOption);



    return 0;
}
