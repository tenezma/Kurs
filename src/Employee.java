import java.util.Objects;

public class Employee {
    private int id;
    private String surname;
    private String name;
    private String midname;
    private int department;
    private int salary;
    private static int counter = 1;

    public Employee(String surname, String name, String midname, int department, int salary) {
        this.id = counter++;
        this.name = name;
        this.surname = surname;
        this.midname = midname;
        this.department = department;
        this.salary = salary;
    }


    public void printShortInfo() {
        System.out.println(surname + " " + salary);
    }

    //реализация equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        Employee employee = (Employee) obj;
        return salary == employee.salary;
    }

    //реализация toString()
    @Override
    public String toString() {
        return "ID= " + id + " ФИО " + getSurname() + " " + getName() + " " + getMidname() + " " + " " +
                "отдел № " + getDepartment() + " зарплата = " + getSalary();
    }

    //геттеры
    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getMidname() {
        return midname;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }

    //сеттеры
    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
