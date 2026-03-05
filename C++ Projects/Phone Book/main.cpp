#include <iostream>
#include <fstream>

using namespace std;

int main()
{
    char again;
    string friends;
    ofstream OutputFile;

    OutputFile.open("PhoneNumber.txt" , ios::app);

    cout << "Do you want to enter a friends phine number? (Y/N) ";
    cin >> again;

    while (toupper(again) == 'Y')
    {
        cout << "Enter the name and phone number in the following format" << endl;
        cout << "Name: 0662227154" << endl;
        cin.ignore();
        getline(cin , friends);

        OutputFile << friends << endl;


        cout << "Do you want to enter a friends phine number? (Y/N) ";
        cin >> again;

    }

    OutputFile.close();


    return 0;
}
