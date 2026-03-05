#include <iostream>
#include <fstream>

using namespace std;

int readFromFile(char* arrAnswers)
{
    ifstream InputFile;
    string line;
    int count = 0;

    InputFile.open("answers.txt");

    if (!InputFile)
    {
        cout << "Couldnt open the file.closing program" <<endl;
    }
    else
    {
        cout << "Reading from the file" << endl;
        while(!InputFile.eof())
        {
            InputFile.get(*(arrAnswers + count));

            count++;
        }
    }
    InputFile.close();
    cout << "Done" << endl;

    return count ;
}

void DisplayData(char *arrAnswers, int counter)
{
    cout << "Content of the array: ";

    for (int k=0; k < counter;k++)
    {
        cout << *(arrAnswers + k);
    }
}

void CountWinners(char *arrAnswers, int counter)
{
    int num = 0;

    for (int k =0; k < counter;k++)
    {
        if (*(arrAnswers + k) == 'N' && *(arrAnswers + k + 1) == 'W' && *(arrAnswers + k + 2) == 'U')
        {
            num++;

        }
    }
    cout << "Number of time NWU appears: " << num << endl;

}

int main()
{
    char arrAnswers[100];
    char *ptrAnswer = arrAnswers;

    int counter;
    int* ptrCount = &counter;



    ofstream Outputfile;
    string name,again;

    Outputfile.open("answers.txt", ios::app);

    cout << "Would you like to enter the name of the best uni (Y/N) to quit: ";
    cin >> again;

    while (again == "Y" || again == "y")
    {
        cout << "Which is the best university in the country: ";
        cin >> name;

        Outputfile << name << endl;

        cout << "Would you like to enter the name of the best uni (Y/N) to quit: ";
        cin >> again;

    }
    Outputfile.close();

    counter = readFromFile(arrAnswers);
    DisplayData(arrAnswers,counter);
    CountWinners(arrAnswers,counter);

    return 0;
}
