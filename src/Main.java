public class Main {
    public static void main(String[] args) {

        EmployeeBook book = new EmployeeBook(5);


        book.addEmployee(0, "Иванов", "Иван", "Иванович", 1, 100);
        book.addEmployee(1, "Сидоров", "Михаил", "Петрович", 1, 200);
        book.addEmployee(2, "Петров", "Василий", "Алексеевич", 1, 300);
        book.addEmployee(3, "Козлов", "Дмитрий", "Даниилович", 1, 400);
        book.addEmployee(4, "Волков", "Георгий", "Сергеевич", 1, 100);

        book.addEmployee(5, "Зайцев", "Василиий", "Дмитриевич", 3, 456);
        book.printAllEmployees();
        book.printMiddleSalary();
        book.tallege();
        book.printShortInfo();
    }
}