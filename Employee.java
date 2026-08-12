package tutorial6;
public class Employee {
    protected int salary;

    public Employee(int salary) {
        this.salary = salary;
    }

    protected void showSalary() {
        System.out.println("Salary: " + salary);
    }
}