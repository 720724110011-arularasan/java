abstract class AttendanceEmployee {
    private final String employeeName;
    private final String policyCode;
    protected final double dailySalary;

    AttendanceEmployee(String employeeName, String policyCode, double dailySalary) {
        this.employeeName = employeeName;
        this.policyCode = policyCode;
        this.dailySalary = dailySalary;
    }

    void recordAttendance(int daysPresent, int totalWorkingDays) {
        System.out.println("Attendance recorded: " + daysPresent + "/" + totalWorkingDays);
    }

    abstract double calculateSalaryDeduction(int absentDays);

    void generateReport(int daysPresent, int totalDays) {
        int absentDays = Math.max(0, totalDays - daysPresent);
        System.out.println("Employee: " + employeeName);
        System.out.println("Policy code: " + policyCode);
        recordAttendance(daysPresent, totalDays);
        System.out.printf("Salary deduction: %.2f%n", calculateSalaryDeduction(absentDays));
    }
}

class PermanentEmployee extends AttendanceEmployee {
    PermanentEmployee(String name, String code, double dailySalary) {
        super(name, code, dailySalary);
    }

    @Override
    double calculateSalaryDeduction(int absentDays) {
        return Math.max(0, absentDays) * dailySalary;
    }
}

class ContractEmployee extends AttendanceEmployee {
    ContractEmployee(String name, String code, double dailySalary) {
        super(name, code, dailySalary);
    }

    @Override
    double calculateSalaryDeduction(int absentDays) {
        // Contract employees have an additional 10% deduction per absent day.
        return Math.max(0, absentDays) * dailySalary * 1.10;
    }
}

public class EmployeeAttendanceSystem {
    public static void main(String[] args) {
        AttendanceEmployee permanent = new PermanentEmployee("Ravi", "POL-P01", 1200);
        AttendanceEmployee contract = new ContractEmployee("Divya", "POL-C02", 1000);

        permanent.generateReport(22, 24);
        System.out.println();
        contract.generateReport(20, 24);
    }
}
