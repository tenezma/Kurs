public class Main {
    public static void main(String[] args) {

        EmployeeBook book = new EmployeeBook();

        book.addEmployee( "Сидоров", "Михаил", "Петрович", 1, 200);
        book.addEmployee( "Петров", "Василий", "Алексеевич", 1, 300);
        book.addEmployee( "Козлов", "Дмитрий", "Даниилович", 1, 400);
        book.addEmployee( "Волков", "Георгий", "Сергеевич", 1, 100);
        book.addEmployee("Зайцев", "Василий", "Дмитриевич", 3, 456);

        book.printAllEmployees();
        book.printMiddleSalary();
        book.calculateTaxes("PROPORTIONAL");
        book.calculateTaxes("PROGRESSIVE");
        book.indexDepartmentSalary(1,10);
        book.findEmployeeWithHighSalary(1,300);
        book.findEmployeesWithLowerSalary(400,3);

        Employee testEmployee = new Employee("Кузин","Ян","Игоревич",1,456);
        boolean contains = book.containsEmployee(testEmployee);
        System.out.println("Сотрудник с такой зарплатой найден: "+ contains);

        Employee foundEmployee =  book.getEmployeeById(3);
        if (foundEmployee != null) {
            System.out.print("Найден сотрудник по ID 3: ");
            foundEmployee.printShortInfo();
        }
    }
}