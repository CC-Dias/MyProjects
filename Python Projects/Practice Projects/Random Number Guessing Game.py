import random

def guess_number_game():
    play_again = True

    while play_again:
        number_to_guess = random.randint(1, 100)
        num_guesses = 0

        guessed_correctly = False
        while not guessed_correctly:
            guess = int(input("Guess the number (between 1 and 100) or enter 0 to quit: "))
            if guess == 0:
                print("Thanks for playing!")
                return

            num_guesses += 1

            if guess < number_to_guess:
                print("Too low, try again.")
            elif guess > number_to_guess:
                print("Too high, try again.")
            else:
                guessed_correctly = True
                print(f"Congratulations! You guessed the number {number_to_guess}!")
                print(f"It took you {num_guesses} guesses.")

        play_again_input = input("Do you want to play again? (yes/no): ")
        play_again = play_again_input.lower() == 'yes'

def main():
    print("Welcome to the Guess the Number Game!")
    guess_number_game()

if __name__ == "__main__":
    main()
