package ArrayList;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Ash", 14));
        students.add(new Student("Bill", 7));
        students.add(new Student("Bob", 22));
        students.add(new Student("Cathy", 3));
        students.add(new Student("Derek", 18));
        students.add(new Student("Evan", 9));
        students.add(new Student("Fiona", 30));
        students.add(new Student("George", 2));
        students.add(new Student("Holly", 11));
        students.add(new Student("Ian", 25));

        System.out.println("Original List:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by name
        SelectionSort.sort(students, new NameComparator());
        System.out.println("\nSorted by Name:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by roll number
        SelectionSort.sort(students, new RollComparator());
        System.out.println("\nSorted by Roll Number:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}

