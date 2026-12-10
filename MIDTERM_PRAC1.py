
def read_numbers(prompt, count, cast):
    
    values = []
    while len(values) < count:
        try:
            values.append(cast(input(f"{prompt} {len(values) + 1}: ")))
        except ValueError:
            print("  Invalid number, try again.")
    return values


def read_list_line(prompt, cast=int):
    while True:
        try:
            return [cast(x) for x in input(prompt).split()]
        except ValueError:
            print("  Invalid input, use numbers separated by spaces.")


# Program 1
def program1():
    arr = read_numbers("Enter real number", 10, float)

   
    total = 0.0
    pos_count = 0
    for x in arr:
        if x > 0:
            total += x
            pos_count += 1
    if pos_count > 0:
        print(f"Sum of positive numbers: {total}")
        print(f"Average of positive numbers: {total / pos_count}")
    else:
        print("There are no positive numbers.")

    
    neg_count = 0
    for x in arr:
        if x < 0:
            neg_count += 1
    print(f"Count of negative numbers: {neg_count}")

   
    minimum = arr[0]
    for x in arr:
        if x < minimum:
            minimum = x
    print(f"Minimum value: {minimum}")


# Program 2
def program2():
    arr = read_numbers("Enter integer", 8, int)
    print("Original array:", arr)

    
    unique = []
    for x in arr:
        if x not in unique:
            unique.append(x)
    print("Array without duplicates:", unique)

    if len(unique) < 2:
        print("Not enough distinct elements for second largest/smallest.")
        return

    
    largest = second_largest = None
    for x in unique:
        if largest is None or x > largest:
            second_largest = largest
            largest = x
        elif second_largest is None or x > second_largest:
            second_largest = x
    print("Second largest element:", second_largest)

    
    smallest = second_smallest = None
    for x in unique:
        if smallest is None or x < smallest:
            second_smallest = smallest
            smallest = x
        elif second_smallest is None or x < second_smallest:
            second_smallest = x
    print("Second smallest element:", second_smallest)


# Program 3
def program3():
    arr = read_list_line("Enter Data in Array: ")
    print("Stored Data in Array:", *arr)
    if not arr:
        print("Array is empty.")
        return

    while True:
        try:
            pos = int(input("Enter poss. of Element to Delete: "))
            if 0 <= pos < len(arr):
                break
            print(f"  Position must be between 0 and {len(arr) - 1}.")
        except ValueError:
            print("  Invalid position.")

   
    for i in range(pos, len(arr) - 1):
        arr[i] = arr[i + 1]
    arr.pop()
    print("New data in Array:", *arr)


# Program 4
def program4():
    while True:
        try:
            size = int(input("Enter Size of Array : "))
            if size > 0:
                break
            print("  Size must be positive.")
        except ValueError:
            print("  Invalid size.")

    while True:
        arr = read_list_line(f"Enter any {size} elements in Array:\n")
        if len(arr) == size:
            break
        print(f"  Please enter exactly {size} elements.")

    evens = [x for x in arr if x % 2 == 0]
    odds = [x for x in arr if x % 2 != 0]
    print("Even Elements:", *evens)
    print("Odd Elements:", *odds)


# Program 5
def program5():
    for i in range(1, 5):
        print("*" + "A*" * (i - 1))


# Program 6
def program6():
    basic = 12000
    da = 0.12 * basic
    hra = 150
    ta = 120
    others = 450
    pf = 0.14 * basic
    it = 0.15 * basic
    net = basic + da + hra + ta + others - (pf + it)

    print(f"Basic salary : ${basic:,.2f}")
    print(f"DA (12%)     : ${da:,.2f}")
    print(f"HRA          : ${hra:,.2f}")
    print(f"TA           : ${ta:,.2f}")
    print(f"Others       : ${others:,.2f}")
    print(f"PF (14%)     : ${pf:,.2f}")
    print(f"IT (15%)     : ${it:,.2f}")
    print(f"Net Salary   : ${net:,.2f}")


# Menu
PROGRAMS = {1: program1, 2: program2, 3: program3,
            4: program4, 5: program5, 6: program6}


def main():
    while True:
        print("============================")
        print("Python Program Practice(1-6)")
        print("============================")
        match PROGRAMS:
            case {1: _, 2: _, 3: _, 4: _, 5: _, 6: _}:
                print("[1] 10 Real Numbers")
                print("[2] 8 Integers")
                print("[3] Delete Element Array")
                print("[4] Even and Odd Elements")
                print("[5] Print Pattern")
                print("[6] Salary Computation")
                
        try:
            choice = int(input("Enter program number: "))
        except ValueError:
            choice = 0

        if choice in PROGRAMS:
            print()
            PROGRAMS[choice]()
        else:
            print("Invalid choice. Please pick 1-6.")

        again = input("\nDo you want to continue ? Y/N ").strip().upper()
        while again not in ("Y", "N"):
            again = input("Please enter Y or N: ").strip().upper()
        if again == "N":
            print("Goodbye!")
            break


if __name__ == "__main__":
    main()