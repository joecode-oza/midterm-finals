from random import randint
from tkinter import Tk, Frame, Label, Entry, Listbox, Button, END

try:
    import pymysql.cursors
except ImportError:
    pymysql = None

try:
    from openpyxl import load_workbook
except ImportError:
    load_workbook = None



def program_31():
    if pymysql is None:
        print("pymysql is not installed. Run: pip install pymysql")
        return
    connection = pymysql.connect(
        host="localhost",
        user="root",
        password="",
        db="students",
        charset="utf8mb4",
        cursorclass=pymysql.cursors.DictCursor,
    )
    try:
        with connection.cursor() as cursor:
            sql = "SELECT `id`, `firstname`, `lastname` FROM `users`"
            cursor.execute(sql)
            for row in cursor.fetchall():
                print("firstname : " + str(row["firstname"]))
                print("lastname : " + str(row["lastname"]))
    finally:
        connection.close()



def program_32():
    window = Tk()
    window.title("Hello Python")
    window.geometry("300x200+10+20")
    window.mainloop()


def program_33():
    window = Tk()
    window.title("Tkinter Form Entry")
    window.geometry("400x300")
    application = Frame(window)
    application.grid()
    label = Label(application, text="Enter your name")
    label.grid(padx=110, pady=10)
    entry = Entry(application, bd=2)
    entry.grid(padx=110, pady=3)
    window.mainloop()



def program_34():
    window = Tk()
    window.title("Tkinter ListBox")
    window.geometry("400x300")
    application = Frame(window)
    application.grid()
    listbox = Listbox(application)
    listbox.insert(1, "Python")
    listbox.insert(2, "C#")
    listbox.insert(3, "JAVA")
    listbox.insert(4, "JAVASCRIPT")
    listbox.grid(padx=110, pady=10)
    window.mainloop()



def program_35():
    if load_workbook is None:
        print("openpyxl is not installed. Run: pip install openpyxl")
        return
    excel_path = "excel.xlsx"
    wb = load_workbook(excel_path)
    sheet = wb.active

    headers = [
        "Name", "Course", "Semester", "Form Number",
        "Contact Number", "Email id", "Address"
    ]
    widths = [30, 10, 10, 20, 20, 40, 50]
    for col_idx, (col_letter, width) in enumerate(zip("ABCDEFG", widths), start=1):
        sheet.column_dimensions[col_letter].width = width
        sheet.cell(row=1, column=col_idx).value = headers[col_idx - 1]

    root = Tk()
    root.configure(background="light green")
    root.title("registration form")
    root.geometry("500x300")

    entries = []
    for row_idx, text in enumerate(headers, start=1):
        Label(root, text=text, bg="light green").grid(row=row_idx, column=0)
        field = Entry(root)
        field.grid(row=row_idx, column=1, ipadx=100)
        entries.append(field)

    for i in range(len(entries) - 1):
        entries[i].bind("<Return>", lambda event, nxt=entries[i + 1]: nxt.focus_set())

    def clear():
        for field in entries:
            field.delete(0, END)

    def insert():
        values = [field.get() for field in entries]
        if all(val == "" for val in values):
            print("empty input")
            return
        next_row = sheet.max_row + 1
        for col_idx, val in enumerate(values, start=1):
            sheet.cell(row=next_row, column=col_idx).value = val
        wb.save(excel_path)
        entries[0].focus_set()
        clear()

    Button(root, text="Submit", fg="Black", bg="Red", command=insert).grid(
        row=len(headers) + 1, column=1
    )
    root.mainloop()



def program_36():
    rand = randint(1, 100)
    counter = 0
    while True:
        counter += 1
        num = int(input("Enter values between 1 and 100 (0 exit):"))
        if num == 0:
            print("You canceled the game.")
            break
        elif num < rand:
            print("Enter a Higher Number.")
        elif num > rand:
            print("Enter a Lower Number.")
        else:
            print("Randomly selected number {0}!".format(rand))
            print("Your guess number {0}".format(counter))
            break



def program_37():
    favorite_fruits = ["apples", "erics", "oranges"]
    print("My favourite fruits {}".format(favorite_fruits))



def program_38():
    items = [3.14, 2.54, "CPU", "WINDOWS 10"]
    print(items)



def program_39():
    weekdays = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday"]
    print(weekdays[4])



def program_40():
    nums = [3, 1, 2]
    nums[0] = 1
    nums[1] = 1
    nums[2] = 2
    print(nums)


def program_41():
    weekdays = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday"]
    print("Friday" in weekdays)
    print("Saturday" in weekdays)



def program_42():
    list1 = [10, 21, 4, 45, 66, 93]
    for num in list1:
        if num % 2 == 0:
            print(num, end=" ")
    print()



def program_43():
    numbers = list(range(3, 19))
    numbers2 = [21, 22, 23, 24, 25]
    combine = numbers + numbers2
    for number in combine:
        if number % 4 == 0:
            print(number)

def program_44():
    i = 1
    while i <= 12:
        print("{} . class".format(i))
        i += 1

def program_45():
    number = input("enter a number: ")
    total = 0
    for digit in number:
        if digit.isdigit():
            total += int(digit)
    print("the sum of the digits of the number:", total)


def program_46():
    number = input("enter a number: ")
    product = 1
    for digit in number:
        if digit.isdigit() and int(digit) != 0:
            product *= int(digit)
    print("digits of the number: ", product)


def program_47():
    text = input("enter a name: ")
    for _ in range(10):
        print(text)


def program_48():
    text = input("enter a name: ")
    i = 0
    while i < 10:
        i += 1
        print(text)


def program_49():
    values = [35, 48, 52, 57, 68, 84]
    total = sum(values)
    piece = len(values)
    print(total / piece)


def program_50():
    total = 0
    while True:
        num = float(input("enter a number: "))
        if num == 0:
            break
        total += num
    print("The sum of the numbers: ", total)


PROGRAMS = {
    31: ("MySQL Fetch Records", program_31),
    32: ("Tkinter Basic Window", program_32),
    33: ("Tkinter Label & Entry", program_33),
    34: ("Tkinter ListBox", program_34),
    35: ("Tkinter Form to Excel", program_35),
    36: ("Number Guessing Game", program_36),
    37: ("Favorite Fruits List", program_37),
    38: ("Mixed Info List", program_38),
    39: ("Weekdays Index 4", program_39),
    40: ("Modify List Elements", program_40),
    41: ("Weekdays Membership Check", program_41),
    42: ("Even Numbers in List", program_42),
    43: ("Combine Lists & Multiples of 4", program_43),
    44: ("While Loop Class List", program_44),
    45: ("Sum of Digits", program_45),
    46: ("Product of Non-Zero Digits", program_46),
    47: ("Print Name (For Loop)", program_47),
    48: ("Print Name (While Loop)", program_48),
    49: ("Mean with sum() and len()", program_49),
    50: ("Sum Until 0", program_50),
}


def main():
    while True:
        print("==========================================")
        print("Python Program Practice (Programs 31-50)")
        print("==========================================")
        for num, (title, _) in PROGRAMS.items():
            print(f"[{num}]: {title}")
        print("0: Exit")

        choice = input("Select a program number to run: ").strip()
        if choice == "0":
            break
        if choice.isdigit() and int(choice) in PROGRAMS:
            _, func = PROGRAMS[int(choice)]
            print(f"\n--- Running Program {choice} ---")
            func()
        else:
            print("Invalid selection.")


if __name__ == "__main__":
    main()