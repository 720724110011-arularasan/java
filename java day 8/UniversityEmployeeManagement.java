abstract class Employee {
    private final int employeeId;
    private final String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.printf("Salary: %.2f%n", calculateSalary());
    }
}

class TeachingStaff extends Employee {
    private final double basicSalary;
    private final double allowance;

    TeachingStaff(int id, String name, double basicSalary, double allowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {
    private final double monthlySalary;
    private final double bonus;

    AdministrativeStaff(int id, String name, double monthlySalary, double bonus) {
        super(id, name);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return monthlySalary + bonus;
    }
}

public class UniversityEmployeeManagement {
    public static void main(String[] args) {
        Employee teacher = new TeachingStaff(101, "Arun", 40000, 8000);
        Employee admin = new AdministrativeStaff(102, "Priya", 30000, 5000);

        teacher.displayDetails();
        System.out.println();
        admin.displayDetails();
    }
}
