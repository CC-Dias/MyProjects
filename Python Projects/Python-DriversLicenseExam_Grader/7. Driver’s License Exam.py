def main():
    # Read the correct answers from a list
    correct_answers = ['A', 'C', 'A', 'A', 'D', 'B', 'C', 'A', 'C', 'B',
                       'A', 'D', 'C', 'A', 'D', 'C', 'B', 'B', 'D', 'A']

    # Read the student's answers from a text file
    with open("student_answers.txt", "r") as file:
        student_answers = file.read().splitlines()

    # Grade the exam
    num_correct = 0
    incorrect_questions = []
    for i in range(len(correct_answers)):
        if student_answers[i] == correct_answers[i]:
            num_correct += 1
        else:
            incorrect_questions.append(i + 1)  # Question numbers start from 1

    # Check if the student passed or failed
    if num_correct >= 15:
        result = "Passed"
    else:
        result = "Failed"

    # Display the results
    print(f"Student {result} the exam.")
    print(f"Total number of correctly answered questions: {num_correct}")
    print(f"Total number of incorrectly answered questions: {20 - num_correct}")
    if len(incorrect_questions) > 0:
        print("List of incorrectly answered questions:", incorrect_questions)


if __name__ == "__main__":
    main()
