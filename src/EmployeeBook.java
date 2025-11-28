public class EmployeeBook {
    private Employee[] employees;
    private int size;

    EmployeeBook(int capacity) {
        employees = new Employee[capacity];
        this.size = 0;
    }

    public EmployeeBook() {
        this(10);
    }

    //добавление нового сотрудника
    public boolean addEmployee(String surname, String name, String midname, int department, int salary) {
        if (size >= employees.length) {
            return false; // нет мест
        }
        Employee employee = new Employee(surname, name, midname, department, salary);
        employees[size] = employee;
        size++;
        return true;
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
        int average = calculation();
        System.out.println("среднее значение зарплат= " + average);
    }

    public int calculation() {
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
    public void calculateTaxes(String taxType) {
        System.out.println("---налоги сотрудников---" + taxType);
        for (Employee employee : employees) {
            if (employee != null) {
                double tax = calculateEmployeeTax(employee, taxType);
                System.out.println(employee.getSurname() + ", размер зарплаты " + employee.getSalary() + ", размер налога " + tax);
            }
        }
    }

    public double calculateEmployeeTax(Employee employee, String taxType) {
        double salary = employee.getSalary();
        switch (taxType) {
            case "PROPORTIONAL":
                return salary * 0.13;

            case "PROGRESSIVE":
                if (salary <= 150) {
                    return salary * 0.13;
                } else if (salary <= 350) {
                    return salary * 0.17;
                } else {
                    return salary * 0.21;
                }
            default:
                throw new IllegalArgumentException("Неизвестный тип налога: " + taxType);
        }
    }


    //индексация
    public void indexDepartmentSalary(int department, double percentage) {
        System.out.println("---Индексация зарплат отдела " + department + " на " + percentage + " % ");

        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department) {
                double oldSalary = employee.getSalary();
                double newSalary = oldSalary * (1 + percentage / 100);
                System.out.println("Сотрудник " + employee.getSurname() + ": " + oldSalary + " -> " + newSalary);

            }
        }
    }

    //Поиск сотрудника отдела с зарплатой больше указанной
    public void findEmployeeWithHighSalary(int department, double minSalary) {
        System.out.println("--- Поиск сотрудника отдела " + department + " с зарплатой > " + minSalary);

        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];
            if (employee != null && employee.getDepartment() == department && employee.getSalary() > minSalary) {
                System.out.println("Найден сотрудник");
                employee.printShortInfo();
                break; // Прерываем поиск после нахождения первого подходящего
            }
        }
    }

    // 6. Вывод первых N сотрудников с зарплатой меньше указанной
    public void findEmployeesWithLowerSalary(double maxSalary, int employeeNumber) {
        System.out.printf("=== Первые %d сотрудников с зарплатой < %.2f ===%n", employeeNumber, maxSalary);

        int count = 0;
        int index = 0;

        while (index < employees.length && count < employeeNumber) {
            Employee employee = employees[index];
            if (employee != null && employee.getSalary() < maxSalary) {
                employee.printShortInfo();
                count++;
            }
            index++;

            if (count >= employeeNumber) {
                break; // Прерываем после нахождения нужного количества
            }
        }
    }
    public boolean containsEmployee(Employee targetEmployee) {
        for (Employee employee : employees) {
            if (employee != null && employee.equals(targetEmployee)) {
                return true;
            }
        }
        return false;
    }
    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}