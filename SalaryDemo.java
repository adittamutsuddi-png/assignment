abstract class EmployeeSalary {
    String name;
    EmployeeSalary(String name) { this.name = name; }
    abstract double calculateSalary();
}

class FullTimeEmployee extends EmployeeSalary {
    double monthlySalary;
    FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }
    @Override
    double calculateSalary() { return monthlySalary; }
}

class PartTimeEmployee extends EmployeeSalary {
    int hoursWorked;
    double hourlyRate;
    PartTimeEmployee(String name, int hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    @Override
    double calculateSalary() { return hoursWorked * hourlyRate; }
}

public class SalaryDemo {
    public static void main(String[] args) {
        EmployeeSalary e1 = new FullTimeEmployee("Karim", 50000);
        EmployeeSalary e2 = new PartTimeEmployee("Nadia", 80, 300);
        System.out.println(e1.name + " Salary: " + e1.calculateSalary());
        System.out.println(e2.name + " Salary: " + e2.calculateSalary());
    }
}
