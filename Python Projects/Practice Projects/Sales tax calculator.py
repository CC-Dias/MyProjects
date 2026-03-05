def main():
    TotalSales = float(input('Enter the amount of the total sales made: '))

    countySales = CalcCountySales(TotalSales)
    stateSales = CalcStateSales(TotalSales)
    TotalSales = CalcTotal(countySales,stateSales)

    print(f'The amount of county sales tax: R{countySales:.2f}')
    print(f'The amount of state sales tax: R{stateSales:.2f}')
    print(f'Total sales tax: R{TotalSales:.2f}')


def CalcCountySales(TotalSales):
    result = TotalSales * 0.025
    return result


def CalcStateSales(TotalSales):
    result = TotalSales * 0.05
    return result


def CalcTotal(countySales,stateSales):
    result = countySales + stateSales
    return result

if __name__ == "__main__":
    main()

    
