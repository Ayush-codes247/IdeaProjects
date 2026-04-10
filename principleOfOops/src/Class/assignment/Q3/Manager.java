package Class.assignment.Q3;

public class Manager extends Employee {
    private final int bonus;

    public Manager(String name, double salary, int bonus) {
        super(name, salary);
        this.bonus = bonus;
    }
    @Override
    public void getDetails() {
        System.out.println("Name: " + super.getName() + " , Salary: " + super.getSalary() + " with added bonus of " + bonus);
    }
}
