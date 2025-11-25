public class EmployeeBook {
    private Employee[] employees;

    EmployeeBook(int size) {
        employees = new Employee[10];
    }

    //добавление нового сотрудника
    public void addEmployee(int index, String surname, String name, String midname, int department, int salary) {
        employees[index] = new Employee(surname, name, midname, department, salary);
    }

    //вывод списка всех сотрудников
    public void printAllEmployees() {
        System.out.println("---сотрудники---");
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.toString());
            }
        }
        System.out.println("---конец списка---");
    }

    //среднее значение зарплат
    public void printMiddleSalary() {
        int avarige = calcul();
        System.out.println("среднее значение зарплат= " + avarige);
    }

    public int calcul() {
        int sum = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                sum = sum + employee.getSalary();
                count++;
            }
        }
        return (int) sum / count;
    }

    // налоговый вычет
    public void tallege() {
        System.out.println("---налоги сотрудников---");
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.getName() + " размер налога " + employee.getSalary() * 0.13 + "p");
            }
        }
    }

    public void printShortInfo() {
        System.out.println("---краткий список сотрудников---");
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.getName() + " " + employee.getSalary());
            }
        }
    }


}