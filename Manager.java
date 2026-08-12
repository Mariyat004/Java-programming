package demo;

import tutorial6.Employee;

public class Manager extends Employee {

    public Manager(int salary) {
        super(salary);
    }

    public void display() {
        System.out.println("Salary accessed from subclass: " + salary);
        showSalary();
    }

    public static void main(String[] args) {
        Manager m = new Manager(50000);
        m.display();
    }
}