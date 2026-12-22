
abstract class Employee {

    final int employeeId;
    String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
    }
}

class TeachingStaff extends Employee {

    double basicSalary;
    double allowance;

    TeachingStaff(int employeeId, String name,
                  double basicSalary, double allowance) {

        super(employeeId, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {

    double basicSalary;
    double bonus;

    AdministrativeStaff(int employeeId, String name,
                        double basicSalary, double bonus) {

        super(employeeId, name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}

public class EmployeeStaff {

    public static void main(String[] args) {

        TeachingStaff teacher =
            new TeachingStaff(101, "Arun", 30000, 5000);

        AdministrativeStaff admin =
            new AdministrativeStaff(102, "Priya", 25000, 3000);

        System.out.println("=== Teaching Staff Details ===");

        teacher.displayDetails();
        System.out.println("Salary: " + teacher.calculateSalary());

        System.out.println();

        System.out.println("=== Administrative Staff Details ===");

        admin.displayDetails();
        System.out.println("Salary: " + admin.calculateSalary());
    }
}
