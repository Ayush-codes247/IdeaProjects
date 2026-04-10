package Class.assignment.Q3;

public class Employee{
    private final String name;
    private final double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void getDetails() {
        System.out.println("Employee name: " + this.name + " salary: " + this.salary);
    }
}
