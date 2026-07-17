package ArrayList;

public class Student {
    private String name;
    private int rollno;

    public Student(String name, int rollno) {
        this.name = name;
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public int getRollno() {
        return rollno;
    }

    @Override
    public String toString() {
        return name + " | Roll No: " + rollno;
    }
}
