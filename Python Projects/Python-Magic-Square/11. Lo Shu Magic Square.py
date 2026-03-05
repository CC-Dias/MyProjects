def is_lo_shu_magic_square(grid):
    # Check if the grid has 3 rows and 3 columns
    if len(grid) != 3 or len(grid[0]) != 3:
        return False

    # Check if the numbers 1 through 9 are present exactly once in the grid
    numbers = set()
    for row in grid:
        for num in row:
            if num < 1 or num > 9:
                return False
            numbers.add(num)
    if len(numbers) != 9:
        return False

    # Calculate the magic sum (sum of each row, column, and diagonal)
    magic_sum = sum(grid[0])

    # Check rows
    for row in grid:
        if sum(row) != magic_sum:
            return False

    # Check columns
    for j in range(3):
        col_sum = sum(grid[i][j] for i in range(3))
        if col_sum != magic_sum:
            return False

    # Check diagonals
    diagonal1_sum = sum(grid[i][i] for i in range(3))
    diagonal2_sum = sum(grid[i][2 - i] for i in range(3))
    if diagonal1_sum != magic_sum or diagonal2_sum != magic_sum:
        return False

    return True

def main():
    # Test the function
    grid1 = [[4, 9, 2],
             [3, 5, 7],
             [8, 1, 6]]
    print("Is grid1 a Lo Shu Magic Square?", is_lo_shu_magic_square(grid1))  # Should print True

    grid2 = [[4, 9, 2],
             [3, 5, 7],
             [8, 1, 7]]
    print("Is grid2 a Lo Shu Magic Square?", is_lo_shu_magic_square(grid2))  # Should print False

if __name__ == "__main__":
    main()
