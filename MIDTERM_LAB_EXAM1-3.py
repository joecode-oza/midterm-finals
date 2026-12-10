#Prpgram 1:Student
class Student:
    def __init__(self, name, s_id, t_fee):
        self.name = name
        self.s_id = s_id
        self.t_fee = t_fee
    def __str__(self):
        return f"Name: {self.name} | Student ID: {self.s_id}\nTuition fee: PHP{self.t_fee:,.2f}"
    
class SchoStudent(Student):
    def __init__(self, name, s_id, t_fee, scho_percent):
        super().__init__(name, s_id, t_fee)
        
        
        if ( 0 <= scho_percent >= 100):
            raise ValueError(f"Scholarship percentage must be between 0 to 100")
                
        self.scho_percent = scho_percent
        
    def calc_payable(self):
        return  self.t_fee - (self.t_fee * self.scho_percent / 100)
    
    def __str__(self):
        return f"{super().__str__()}\nScholarship: {self.scho_percent}%\nPayable Fee: PHP{self.calc_payable():,.2f}"
#Program 2: Book
class Book:
    def __init__(self, title, author, price):
        self.title = title
        self.author = author
        self.price = price
    def __str__(self):
        return f"Book: {self.title} | Author: {self.author}\nPrice: PHP. {self.price:,.2f}"

class Ebook(Book):
    def __init__(self, title, author, price, file_size):
        super().__init__(title, author, price)
        self.file_size = file_size

    def __str__(self):
        return f"{super().__str__()} | File size: {self.file_size} MB"
def main():
    students = [ SchoStudent("Joel Cardoza", "0125007448", 40000.00, 45), SchoStudent("Ainge Cardoza", "01256308978", 45500.00, 75)]

    print("==============================================================================")
    for stupident in students:
        print(stupident)
        print()
    print("==============================================================================")
    books = [Book("Python Basics", "Maria Santos", 450), 
            Ebook("Learning OOP", "Ana Cruz", 300, 5), 
            Ebook("Life and Works of Doc Sultana", "Maksuda Sultana, Phd", 1000, 105)]
    for book in books:
        print(book)
        print()
    print("==============================================================================")
if __name__ == "__main__":
    main()
   