#include <iostream>

using namespace std;

void inputData(int *pValues, int *pcounter)
{
    for (int k =0; k < *pcounter; k++)
    {
        cout << "\nEnter a value: ";
        cin >> *(pValues + k);
    }
}

void displayData(int *pValues, int *pcounter)
{
    cout << "\nThe arrays" << endl;
    for (int k = 0; k < *pcounter; k++)
    {
        cout << *(pValues + k) << " ";
    }
}

int findValue (int *pValues, int *pcounter, int *pfind )
{
    int counting = 0;
    int *pcount = &counting;

    for (int k = 0; k < *pcounter; k++)
    {
        if (*(pValues + k) == *pfind)
        {
            *pcount = *pcount + 1;
        }
    }

    return *pcount;
}

int main()
{
    int values [10];
    int *pValues = values;

    int counter = 10;
    int* pcounter = &counter;

    int findNum = 0;
    int * pfind = &findNum;

    inputData(pValues, pcounter);
    displayData(pValues, pcounter);

    cout << "Enter a value: ";
    cin >> *pfind;

    cout << "\nThe value of " << *pfind << " occurs "
         << findValue(pValues, pcounter, pfind)
         << " times in the array." << endl;



    return 0;
}
