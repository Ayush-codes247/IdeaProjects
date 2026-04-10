package Class.assignment.Q1;

public class Student {
    private long rollNo;
    private String name;
    static int studentCount = 0;
    private int id;

    public Student(long rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
        studentCount++;
        this.id = studentCount;
    }
    public void display() {
        System.out.println("Student " + this.id + ": Roll no. -> "+ this.rollNo + ", Name -> " + this.name);
    }
}
