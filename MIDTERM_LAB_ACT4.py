from dataclasses import dataclass

# program 1

def run_program_1() -> None:
    print("\n=== Program 1: Account Balance Manager ===")
    balance = float(input("Enter initial account balance: "))
    withdraw = float(input("Enter amount to withdraw: "))
    balance -= withdraw

    deposit = float(input("Enter amount to deposit: "))
    balance += deposit

    print(f"New balance: {balance:.2f}")


# program 2

@dataclass
class Date:
    year: int
    month: int
    day: int

    def __str__(self) -> str:
        return f"{self.year:04d}-{self.month:02d}-{self.day:02d}"


class Patient:
    def __init__(
        self,
        name: str,
        admission_date: Date,
        disease: str,
        discharge_date: Date,
    ):
        self.name = name
        self.admission_date = admission_date
        self.disease = disease
        self.discharge_date = discharge_date

    def display(self) -> None:
        print(
            f"Name: {self.name} | Admitted: {self.admission_date} | "
            f"Disease: {self.disease} | Discharged: {self.discharge_date}"
        )


class IndoorPatient(Patient):
    def __init__(
        self,
        name: str,
        admission_date: Date,
        disease: str,
        discharge_date: Date,
        age: int,
    ):
        super().__init__(name, admission_date, disease, discharge_date)
        self.age = age

    def is_pediatric(self) -> bool:
        return self.age < 12

    def display(self) -> None:
        print(
            f"Name: {self.name} | Age: {self.age} | "
            f"Admitted: {self.admission_date} | Disease: {self.disease} | "
            f"Discharged: {self.discharge_date}"
        )


def prompt_date(label: str) -> Date:
    print(f"Enter {label} date:")
    year = int(input("  Year (YYYY): "))
    month = int(input("  Month (1-12): "))
    day = int(input("  Day (1-31): "))
    return Date(year=year, month=month, day=day)


def run_program_2() -> None:
    print("\n=== Program 2: Hospital Indoor Patient Database ===")
    patients: list[IndoorPatient] = []

    count = int(input("How many indoor patients do you want to enter? "))
    for i in range(1, count + 1):
        print(f"\n--- Patient #{i} ---")
        name = input("Name of the patient: ").strip()
        admission_date = prompt_date("admission")
        disease = input("Disease: ").strip()
        discharge_date = prompt_date("discharge")
        age = int(input("Age: "))

        patients.append(
            IndoorPatient(
                name=name,
                admission_date=admission_date,
                disease=disease,
                discharge_date=discharge_date,
                age=age,
            )
        )

    print("\n--- All Indoor Patients ---")
    if not patients:
        print("No patients recorded.")
    else:
        for patient in patients:
            patient.display()

    print("\n--- Pediatric Patients (Age less than 12) ---")
    pediatric_patients = [p for p in patients if p.is_pediatric()]
    if not pediatric_patients:
        print("No pediatric patients found.")
    else:
        for patient in pediatric_patients:
            patient.display()



# program 3

class Professor:
    def __init__(self, name: str, salary: float):
        self.name = name
        self.salary = salary

    def __str__(self) -> str:
        return f"Name: {self.name}\nSalary: {self.salary:.2f}"


class Dean(Professor):
    def __init__(self, name: str, salary: float, department: str):
        super().__init__(name, salary)
        self.department = department

    def __str__(self) -> str:
        return (
            f"Name: {self.name}\n"
            f"Department: {self.department}\n"
            f"Salary: {self.salary:.2f}"
        )


class Executive(Dean):
    def __init__(self, name: str, salary: float, department: str = "Executive"):
        super().__init__(name, salary, department)

    def __str__(self) -> str:
        return f"Executive\n{super().__str__()}"


def run_program_3() -> None:
    print("\n=== Program 3: Professor / Dean / Executive Test ===")
    prof = Professor(name="Dr. Alan Grant", salary=65000.00)
    print("[Professor]")
    print(prof)

    print("\n[Dean]")
    dean = Dean(name="Dr. Ellie Sattler", salary=85000.00, department="Biology")
    print(dean)

    print("\n[Executive]")
    exec_member = Executive(name="John Hammond", salary=150000.00, department="Board")
    print(exec_member)



# Menu 
def main() -> None:
    while True:
        print("==========================================")
        print("Python Program Activity 4")
        print("==========================================")
        print("[1] Program 1: Account Balance Manager")
        print("[2] Program 2: Hospital Indoor Patient Database")
        print("[3] Program 3: Professor / Dean / Executive")
        print("[4] Run All (1 -> 2 -> 3)")
        print("[0] Exit")

        choice = input("\nSelect an option: ").strip()

        if choice == "1":
            run_program_1()
        elif choice == "2":
            run_program_2()
        elif choice == "3":
            run_program_3()
        elif choice == "4":
            run_program_1()
            run_program_2()
            run_program_3()
        elif choice == "0":
            print("Exiting program.")
            break
        else:
            print("Invalid selection. Please choose a valid menu option.")


if __name__ == "__main__":
    main()