package tutorial6;

public class TestEmployee {
    public static void main(String[] args) {
        Employee e = new Employee(50000);

        System.out.println(e.salary);
        e.showSalary();
    }
}