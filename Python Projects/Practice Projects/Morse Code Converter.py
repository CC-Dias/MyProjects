MORSE_CODE_DICT = {
    'A': '.-', 'B': '-...', 'C': '-.-.', 'D': '-..', 'E': '.', 'F': '..-.', 'G': '--.', 'H': '....',
    'I': '..', 'J': '.---', 'K': '-.-', 'L': '.-..', 'M': '--', 'N': '-.', 'O': '---', 'P': '.--.',
    'Q': '--.-', 'R': '.-.', 'S': '...', 'T': '-', 'U': '..-', 'V': '...-', 'W': '.--', 'X': '-..-',
    'Y': '-.--', 'Z': '--..',
    '0': '-----', '1': '.----', '2': '..---', '3': '...--', '4': '....-', '5': '.....', '6': '-....',
    '7': '--...', '8': '---..', '9': '----.',
    ',': '--..--', '.': '.-.-.-', '?': '..--..', "'": '.----.', '!': '-.-.--', '/': '-..-.', 
    '(': '-.--.', ')': '-.--.-', '&': '.-...', ':': '---...', ';': '-.-.-.', '=': '-...-', 
    '+': '.-.-.', '-': '-....-', '_': '..--.-', '"': '.-..-.', '$': '...-..-', '@': '.--.-.'
}

def string_to_morse(input_string):
    # Convert the input string to uppercase to match the dictionary keys
    input_string = input_string.upper()
    
    # List to store the morse code for each character
    morse_code_list = []
    
    for char in input_string:
        if char in MORSE_CODE_DICT:
            morse_code_list.append(MORSE_CODE_DICT[char])
        elif char == ' ':
            morse_code_list.append('/')  # Use '/' to represent spaces between words in Morse code
        else:
            morse_code_list.append('?')  # Use '?' for unknown characters
    
    # Join the Morse code with a space separator for readability
    morse_code_string = ' '.join(morse_code_list)
    return morse_code_string

def main():
    # Ask the user to enter a string
    user_input = input("Enter a string to convert to Morse code: ")
    
    # Convert the string to Morse code
    morse_code = string_to_morse(user_input)
    
    # Print the Morse code
    print("Morse code:", morse_code)

# Call the main function to run the program
if __name__ == "__main__":
    main()
