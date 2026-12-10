import datetime
import math
import random


def program_1():
    print("Hello World")


def program_2():
    usertext = input("What is your name? ")
    print("Hello", usertext)


def program_3():
    num1 = input("Enter first number: ")
    num2 = input("Enter second number: ")
    total = float(num1) + float(num2)
    print(f"The sum of {num1} and {num2} is {total}")


def program_4():
    num1 = float(input("Enter first number: "))
    num2 = float(input("Enter second number: "))
    average = (num1 + num2) / 2
    print(f"average: {average}")


def program_5():
    visagrade = float(input("Enter your visa grade: "))
    finalgrade = float(input("Enter your final grade: "))
    average = (visagrade * 0.3) + (finalgrade * 0.7)
    print(f"average: {average}")


def program_6():
    firstexam = float(input("Your first exam: "))
    secondexam = float(input("Your second exam: "))
    thirdexam = float(input("Your third exam: "))
    average = (firstexam + secondexam + thirdexam) / 3
    print(f"average: {average}")


def program_7():
    average = float(input("Enter average: "))
    if average >= 50:
        print("Passed")
    else:
        print("Failed")


def program_8():
    num = int(input("Enter a number: "))
    if num % 2 == 0:
        print(f"{num} is Even")
    else:
        print(f"{num} is Odd")


def program_9():
    num = float(input("Enter a number: "))
    if num > 0:
        print("Positive number")
    elif num == 0:
        print("Zero")
    else:
        print("Negative number")


def program_10():
    print("Body Mass Index calculation program")
    height = float(input("Enter height (m): "))
    weight = float(input("Enter weight (kg): "))
    index = weight / (height * height)

    if index <= 18:
        print(f"\nUnderweight BMI: {index:.2f}")
    elif index <= 25:
        print(f"\nNormal/Overweight range BMI: {index:.2f}")
    elif index <= 30:
        print(f"\nObese BMI: {index:.2f}")
    else:
        print(f"\nSeverely obese BMI: {index:.2f}")


def program_11():
    age = int(input("Enter age: "))
    if age < 18:
        print("Your Age Is Not Eligible To Get A Driver's License")
    else:
        print("Your Age Is Eligible To Get Your License")


def program_12():
    for i in range(1, 101):
        print(i)


def program_13():
    for i in range(1, 101):
        if i % 2 == 0:
            print(i)


def program_14():
    for i in range(1, 101):
        if i % 2 != 0:
            print(i)


def program_15():
    for i in range(1, 101):
        if i % 3 == 0 or i % 5 == 0:
            print(i)


def program_16():
    num = int(input("Enter number: "))
    for i in range(1, num + 1):
        print(i)


def program_17():
    short = int(input("Enter short side: "))
    tall = int(input("Enter tall side: "))
    area = short * tall
    perimeter = 2 * (short + tall)
    print(f"area: {area}")
    print(f"perimeter: {perimeter}")


def program_18():
    word = input("Enter text (default 'mrhuseyin'): ") or "mrhuseyin"
    for char in word:
        print(char)


def program_19():
    sum_of_numbers = 0
    num1 = int(input("First number: "))
    num2 = int(input("Second number: "))
    start, end = min(num1, num2), max(num1, num2)
    for i in range(start + 1, end):
        sum_of_numbers += i
    print(f"Sum of numbers between {num1} and {num2}: {sum_of_numbers}")


def program_20():
    selection = input("Press (1) for Cinema, (2) for Theater: ")
    student = input("Are you a student (Y/N): ")
    price = 0

    if selection == "1":
        price = 10
    elif selection == "2":
        price = 5
    else:
        print("Invalid selection.")
        return

    if student.lower() == "y":
        price = price / 2

    print(f"The fee you have to pay: {price}")


def program_21():
    num = int(input("Enter a number: "))
    if num > 1:
        for i in range(2, num):
            if num % i == 0:
                print(num, "is not a prime number")
                print(i, "times", num // i, "is", num)
                break
        else:
            print(num, "is a prime number")
    else:
        print(num, "is not a prime number")


def program_22():
    num_list = []
    even_sum = 0
    odd_sum = 0

    count = int(input("Please enter the Total Number of List Elements: "))
    for i in range(1, count + 1):
        value = int(input(f"Please enter the Value of {i} Element: "))
        num_list.append(value)

    for val in num_list:
        if val % 2 == 0:
            even_sum += val
        else:
            odd_sum += val

    print("\nThe Sum of Even Numbers in this List =", even_sum)
    print("The Sum of Odd Numbers in this List =", odd_sum)


def program_23():
    salary = float(input("Enter current salary: "))
    raise_rate = float(input("Salary raise rate (%): "))
    new_salary = salary + (salary * raise_rate / 100)
    print("Increased salary:", new_salary)


def find_diameter(radius):
    return 2 * radius


def find_circumference(radius):
    return 2 * math.pi * radius


def find_area(radius):
    return math.pi * radius * radius


def program_24():
    r = float(input("Please Enter the radius of a circle: "))
    diameter = find_diameter(r)
    circumference = find_circumference(r)
    area = find_area(r)

    print(f"\nDiameter Of a Circle = {diameter:.2f}")
    print(f"Circumference Of a Circle = {circumference:.2f}")
    print(f"Area Of a Circle = {area:.2f}")


def area_rectangle(a, b):
    return a * b


def perimeter_rectangle(a, b):
    return 2 * (a + b)


def program_25():
    a = float(input("Enter width (default 5): ") or 5)
    b = float(input("Enter height (default 6): ") or 6)
    print("Area =", area_rectangle(a, b))
    print("Perimeter =", perimeter_rectangle(a, b))


def program_26():
    lower = int(input("Enter Lower bound: "))
    upper = int(input("Enter Upper bound: "))
    if lower >= upper:
        print("Lower bound must be less than upper bound.")
        return

    x = random.randint(lower, upper)
    max_guesses = max(1, round(math.log(upper - lower + 1, 2)))
    print(f"\n\tYou've only {max_guesses} chances to guess the integer!\n")

    count = 0
    while count < max_guesses:
        count += 1
        guess = int(input("Guess a number: "))
        if x == guess:
            print(f"Congratulations you did it in {count} try/tries!")
            break
        elif x > guess:
            print("You guessed too small!")
        else:
            print("You Guessed too high!")
    else:
        print(f"\nThe number is {x}")
        print("\tBetter Luck Next time!")


def program_27():
    date_str = input("Enter the date (for example: 09 02 2019): ").strip()
    day_name = [
        "Monday",
        "Tuesday",
        "Wednesday",
        "Thursday",
        "Friday",
        "Saturday",
        "Sunday",
    ]
    day_index = datetime.datetime.strptime(date_str, "%d %m %Y").weekday()
    print(day_name[day_index])


def find_missing(lst):
    return [x for x in range(lst[0], lst[-1] + 1) if x not in lst]


def program_28():
    lst = [1, 2, 4, 6, 7, 9, 10]
    print("Sample list:", lst)
    print("Missing numbers:", find_missing(lst))


def program_29():
    char_list = ["a", "b", "c"]
    text = input("Enter a string (default 'abcd'): ") or "abcd"
    matched_list = [ch in char_list for ch in text]
    print(matched_list)
    string_contains_chars = all(matched_list)
    print("All characters in ['a', 'b', 'c']:", string_contains_chars)


def program_30():
    even_nums = []
    odd_nums = []
    total = 0

    while True:
        user_in = input("Give me an integer or type 'done' to be done: ").strip()
        if user_in.lower() == "done":
            break
        num = int(user_in)
        total += num
        if num % 2 == 0:
            even_nums.append(num)
        else:
            odd_nums.append(num)

    even_avg = sum(even_nums) / len(even_nums) if even_nums else 0
    odd_avg = sum(odd_nums) / len(odd_nums) if odd_nums else 0

    print("Total:", total)
    print("Even Average:", even_avg)
    print("Odd Average:", odd_avg)


PROGRAMS = {
    1: ("Print Hello World", program_1),
    2: ("Hello + Username", program_2),
    3: ("Add 2 Numbers", program_3),
    4: ("Average of 2 Numbers", program_4),
    5: ("Visa & Final Grade Average", program_5),
    6: ("Average of 3 Written Grades", program_6),
    7: ("Class Pass Status (Passed/Failed)", program_7),
    8: ("Odd or Even Number", program_8),
    9: ("Positive, Negative, or Zero", program_9),
    10: ("Body Mass Index (BMI)", program_10),
    11: ("Driver's License Eligibility", program_11),
    12: ("List Numbers 1 to 100", program_12),
    13: ("List Even Numbers 1 to 100", program_13),
    14: ("List Odd Numbers 1 to 100", program_14),
    15: ("Divisible by 3 or 5 (1 to 100)", program_15),
    16: ("List Numbers 1 to N", program_16),
    17: ("Rectangle Area & Perimeter", program_17),
    18: ("Print Letters Vertically", program_18),
    19: ("Sum of Numbers Between Two Numbers", program_19),
    20: ("Cinema or Theater Ticket Price", program_20),
    21: ("Prime Number Check", program_21),
    22: ("Sum of Odd & Even Numbers in List", program_22),
    23: ("Increased Salary Calculation", program_23),
    24: ("Circle Diameter, Circumference & Area", program_24),
    25: ("Rectangle Area & Perimeter (Functions)", program_25),
    26: ("Number Guessing Game", program_26),
    27: ("Day of the Week for a Date", program_27),
    28: ("Find Missing Numbers in Sorted Range", program_28),
    29: ("Check Characters Against List", program_29),
    30: ("Total & Even/Odd Averages", program_30),
}


def main():
    while True:
        print("==============================================")
        print("Python Program Activity 1")
        print("==============================================")
        for num, (title, _) in PROGRAMS.items():
            print(f"[{num:2d}] {title}")
        print("[0] Exit")

        choice = input("\nSelect a program (0-30): ").strip()
        if choice == "0":
            print("Program Terminated. Goodbye!")
            break
        if choice.isdigit() and int(choice) in PROGRAMS:
            num = int(choice)
            print(f"\n--- Running Program {num}: {PROGRAMS[num][0]} ---")
            PROGRAMS[num][1]()
        else:
            print("Invalid choice! Please enter a number from 0 to 30.")


if __name__ == "__main__":
    main()