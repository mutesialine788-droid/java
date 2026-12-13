
class Employee {
    private double salary;

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary!");
        }
    }

    public double getSalary() {
        return salary;
    }
}

public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.setSalary(250000);

        System.out.println("Salary: " + employee.getSalary());

        employee.setSalary(-1000);
    }
}