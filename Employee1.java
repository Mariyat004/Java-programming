package tutorial4;
import java.util.Scanner;

class Employee1 {
    int empId;
    String empName;
    double salary;

    Employee1(int id, String name, double sal) {
        empId = id;
        empName = name;
        salary = sal;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee1[] emp = new Employee1[2];

        for (int i = 0; i < 2; i++) {
            System.out.println("Enter details of Employee " + (i + 1));

            System.out.print("Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();

            emp[i] = new Employee1(id, name, salary);
        }

        System.out.println("\nEmployee Details:");
        for (Employee1 e : emp) {
            e.displayEmployee();
        }

        sc.close();
    }
}

