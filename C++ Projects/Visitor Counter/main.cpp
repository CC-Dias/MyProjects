#include <iostream>

using namespace std;

void fillArr(int* pVisitors, int &counter)
{
    const int SIZE = 10;

    while (counter < SIZE)
    {
        cout << "Enter the number of visitors for day " << (counter+1) << ": ";
        cin >> *(pVisitors + counter);

        // Break out of loop if user enters -1
        if (*(pVisitors + counter) == -1) {
            break;
        }

        counter++;
    }

}
void displayArr(int* Visitors, int* pCounter)
{
    cout << "\nList of visitors per day" << endl;

    for(int k = 0; k < *pCounter; k++)
    {
        cout << "Day " << (k+1) << ": " << *(Visitors + k) << endl;
    }

}

void displayLowest(int* pVisitors, int* pCounter)
{
    int lowest = *pVisitors;
    int *plow = &lowest;
    int lowest_day = 0;
    int *pLowDay = &lowest_day;

    for(int k = 0; k < *pCounter; k++)
    {
        if(*(pVisitors + k) < *plow)
        {
            *plow = *(pVisitors + k);
            *pLowDay = k;
        }
    }

    cout << "\nDay with the least number of visitors is day "
    << *pLowDay + 1 << " with " << *plow
    << " visitors." << endl;

}

void displayHighest(int* pVisitors, int* pCounter)
{
    int highest = *pVisitors;
    int *phigh = &highest;
    int highest_day = 0;
    int *pHighDay = &highest_day;

    for(int k = 0; k < *pCounter; k++)
    {
        if(*(pVisitors + k) > *phigh)
        {
            *phigh = *(pVisitors + k);
            *pHighDay = k;
        }
    }

    cout << "\nDay with the most number of visitors is day "
    << *pHighDay + 1 << " with " << *phigh
    << " visitors." << endl;

}





int main()
{
   const int SIZE = 10;
    int arrVisitors[SIZE];
    int counter = 0;

    fillArr(arrVisitors,counter);

    displayArr(arrVisitors, &counter);

    displayHighest(arrVisitors, &counter);
    displayLowest(arrVisitors, &counter);








    return 0;
}
