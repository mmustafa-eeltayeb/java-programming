class EmployeeQ48 {
    private double salary;

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary must be positive.");
        }
    }

    public double getSalary() {
        return salary;
    }
}

public class Q48_EmployeeSalaryValidation {
    public static void main(String[] args) {
        EmployeeQ48 employee = new EmployeeQ48();

        employee.setSalary(3500.0);
        System.out.println("Salary: " + employee.getSalary());

        employee.setSalary(-500.0);
        System.out.println("Salary after invalid update: " + employee.getSalary());
    }
}
