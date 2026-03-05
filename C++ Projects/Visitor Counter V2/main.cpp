#include <iostream>

using namespace std;

int main()
{
    const int MAX = 6;
    int arrVisitor[MAX];

    int *pVisit = arrVisitor;

    int lowest = INT_MAX;
    int *plow = &lowest;


    int maxDay = 0, lowDay = 0;
    int *pMaxDay = &maxDay;
    int *pLowDay = &lowDay;

    for ( int k = 0;k < MAX; k++ )
    {
        cout << "Enter the number of visitors for day "
             << k + 1 << ": ";
        cin >> *(arrVisitor + k);
    }

    int highest = *arrVisitor;
    int *pHigh = &highest;

    cout << endl;
    cout << "\nList of visitors per day" << endl;

    for ( int k = 0;k < MAX; k++ )
    {
        cout << "Day " << k + 1 << ": "
        << *(arrVisitor + k) << endl;

        if (*(arrVisitor + k) > *pHigh)
        {
            *pHigh = *(arrVisitor + k);
            *pMaxDay = k + 1;
        }

        if (*(arrVisitor + k) < *plow)
        {
            *plow = *(arrVisitor + k);
            *pLowDay = k + 1;
        }
    }

    cout << "\nday with the least number of visitors is day "
         << *pLowDay << " with " << *plow << " visitors." << endl;
    cout << "Day with the most number of visitors is day " << *pMaxDay << " with " << *pHigh << " visitors." << endl;



    return 0;
}
