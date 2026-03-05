#include <iostream>
#include <fstream>
#include <cctype>  // for toupper()

using namespace std;

int main()
{
    ofstream OutputFile;
    char arrNames[10][20];  // Array to hold names
    char letter;

    // Write names to the file "names.dat"
    OutputFile.open("names.dat", ios::out | ios::binary);
    if (!OutputFile) {
        cerr << "Error opening file for writing!" << endl;
        return 1;
    }

    for (int k = 0; k < 10; k++) {
        cout << "Enter name and surname: ";
        cin.getline(arrNames[k], sizeof(arrNames[k]));
        OutputFile.write((char*)arrNames[k], sizeof(arrNames[k]));
    }
    OutputFile.close();

    // Ask for a letter to filter names
    cout << "Enter the first letter of the name of the student: ";
    cin >> letter;
    cin.ignore();  // To avoid issues with leftover newline characters

    // Open "selectednames.dat" for writing the selected names
    OutputFile.open("selectednames.dat", ios::out | ios::binary);
    if (!OutputFile) {
        cerr << "Error opening file for writing selected names!" << endl;
        return 1;
    }

    // Write the names that start with the specified letter to "selectednames.dat"
    for (int k = 0; k < 10; k++) {
        if (toupper(arrNames[k][0]) == toupper(letter)) {
            OutputFile.write((char*)arrNames[k], sizeof(arrNames[k]));
        }
    }
    OutputFile.close();

    // Read names from "names.dat"
    ifstream InputFile;
    char readName[20];  // Temporary array to hold names read from the file

    InputFile.open("names.dat", ios::in | ios::binary);
    if (!InputFile) {
        cerr << "Error opening file for reading!" << endl;
        return 1;
    }


    cout << "Names from 'names.dat':" << endl;
    while (InputFile.read(reinterpret_cast<char*>(readName), sizeof(readName))) {
        cout << readName << endl;
    }
    InputFile.close();


    return 0;
}
