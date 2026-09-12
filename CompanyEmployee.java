// NOTE: The assignment (M5) also calls this class "Employee", but M3 in this
// same week already defines a different "Employee" class (empId/empName/salary/isIntern).
// Renamed to CompanyEmployee here to avoid a duplicate-class conflict while keeping
// every required field/method from the M5 spec intact.
public class CompanyEmployee {
    String empName;
    double salary;
    static String companyName = "Bright Horizon Technologies";
    static int employeeCount = 0;

    public CompanyEmployee(String empName, double salary) {
        this.empName = empName;
        this.salary = salary;
        employeeCount++;
    }

    static void printCompanyInfo() {
        System.out.println(companyName);
        System.out.println("Employees on record: " + employeeCount);
    }

    public static void main(String[] args) {
        CompanyEmployee e1 = new CompanyEmployee("Ravi", 40000);
        CompanyEmployee e2 = new CompanyEmployee("Anitha", 55000);
        CompanyEmployee e3 = new CompanyEmployee("Karthik", 62000);

        CompanyEmployee.printCompanyInfo();
    }
}
