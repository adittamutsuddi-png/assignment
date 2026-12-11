class Employee {
    String name;
    double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    void displayInfo() {
        System.out.println("Name: " + name + ", Base Salary: " + baseSalary);
    }
}

class Manager extends Employee {
    double bonus;

    Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    void manageTeam() {
        System.out.println(name + " manages the team. Total Pay: " + (baseSalary + bonus));
    }
}

class Developer extends Employee {
    String programmingLanguage;

    Developer(String name, double baseSalary, String programmingLanguage) {
        super(name, baseSalary);
        this.programmingLanguage = programmingLanguage;
    }

    void writeCode() {
        System.out.println(name + " writes code in " + programmingLanguage);
    }
}

public class CompanyDemo {
    public static void main(String[] args) {
        Manager m = new Manager("Ayesha", 80000, 15000);
        Developer d = new Developer("Tariq", 65000, "Java");

        m.displayInfo();
        m.manageTeam();
        d.displayInfo();
        d.writeCode();
    }
}
