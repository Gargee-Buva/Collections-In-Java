import java.util.*;

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return name + " (" + age + ")";
    }
}

public class ComparatorExample2{
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Alice", 22));
        students.add(new Student("Bob", 18));
        students.add(new Student("Charlie", 20));
        students.add(new Student("Dan", 25));
        students.add(new Student("Eve", 19));

        // Sort by name length (shortest to longest)
        students.sort(new Comparator<Student>() {  // is an anonymous inner class.
            public int compare(Student s1, Student s2) { //method
                return Integer.compare(s1.name.length(), s2.name.length());
            }
        });

        System.out.println("Sorted by name length:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by age in descending order
        students.sort(new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return Integer.compare(s2.age, s1.age); // reverse order
            }
        });

        System.out.println("\nSorted by age (descending):");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
