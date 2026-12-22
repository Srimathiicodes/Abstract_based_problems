
abstract class Employee {

    String name;
    final String policyCode;
    int presentDays;
    int absentDays;

    Employee(String name, String policyCode,
             int presentDays, int absentDays) {

        this.name = name;
        this.policyCode = policyCode;
        this.presentDays = presentDays;
        this.absentDays = absentDays;
    }

    void recordAttendance() {
        System.out.println("Attendance Recorded");
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Employee Name: " + name);
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
    }
}

class PermanentEmployee extends Employee {

    double dailySalary;

    PermanentEmployee(String name, String policyCode,
                      int presentDays, int absentDays,
                      double dailySalary) {

        super(name, policyCode, presentDays, absentDays);
        this.dailySalary = dailySalary;
    }

    @Override
    double calculateDeduction() {
        return absentDays * dailySalary;
    }
}

class ContractEmployee extends Employee {

    double dailySalary;

    ContractEmployee(String name, String policyCode,
                     int presentDays, int absentDays,
                     double dailySalary) {

        super(name, policyCode, presentDays, absentDays);
        this.dailySalary = dailySalary;
    }

    @Override
    double calculateDeduction() {
        return absentDays * dailySalary * 1.5;
    }
}

public class EmpAttend {
    public static void main(String[] args) {

        PermanentEmployee p =
            new PermanentEmployee("Arun", "P101", 25, 5, 1000);

        ContractEmployee c =
            new ContractEmployee("Priya", "C102", 26, 4, 800);

        System.out.println("Permanent Employee Report");
        p.recordAttendance();
        p.generateReport();
        System.out.println("Salary Deduction: " +
                           p.calculateDeduction());

        System.out.println();

        System.out.println("Contract Employee Report");
        c.recordAttendance();
        c.generateReport();
        System.out.println("Salary Deduction: " +
                           c.calculateDeduction());
    }
}
