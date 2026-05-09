class Employee {
    String name;
    int employeeID;
    double salary;

    Employee(String name, int employeeID, double salary) {
        this.name = name;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Name: " + name);
    }

    void calculateAndDisplaySalary() {
        System.out.println("Base Salary: $" + salary);
    }
}

// Subclass for Full-Time Employees
class FullTimeEmployee extends Employee {
    double bonus;

    FullTimeEmployee(String name, int employeeID, double salary, double bonus) {
        super(name, employeeID, salary);
        this.bonus = bonus;
    }

    @Override
    void calculateAndDisplaySalary() {
        double totalSalary = salary + bonus;
        System.out.println("Type: Full-Time Employee");
        System.out.println("Base Salary: $" + salary);
        System.out.println("Bonus: $" + bonus);
        System.out.println("Total Salary: $" + totalSalary);
    }
}

// Subclass for Part-Time Employees
class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String name, int employeeID, int hoursWorked, double hourlyRate) {
        super(name, employeeID, 0);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    void calculateAndDisplaySalary() {
        double totalSalary = hoursWorked * hourlyRate;
        System.out.println("Type: Part-Time Employee");
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: $" + hourlyRate);
        System.out.println("Total Salary: $" + totalSalary);
    }
}

 class Employeemain {
    public static void main(String[] args) {
        FullTimeEmployee ftEmp = new FullTimeEmployee("Alice Johnson", 101, 5000, 1200);
        PartTimeEmployee ptEmp = new PartTimeEmployee("Bob Smith", 102, 80, 25);

        System.out.println("--- Employee Management System ---\n");

        ftEmp.displayDetails();
        ftEmp.calculateAndDisplaySalary();

        System.out.println("\n----------------------------\n");

        ptEmp.displayDetails();
        ptEmp.calculateAndDisplaySalary();
    }
}