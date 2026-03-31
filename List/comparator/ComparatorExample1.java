/*In Java, the Comparator interface is used to define custom sorting logic for objects. 
It allows you to compare two objects and decide their order when sorting a collection 
like a List, Set, or Map. */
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

public class ComparatorExample1{
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Alice", 22));
        students.add(new Student("Bob", 18));
        students.add(new Student("Charlie", 20));

        // Sort by age using Comparator (ascending)
        Collections.sort(students, new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return Integer.compare(s1.age, s2.age);
            }
        });

        System.out.println("Sorted by age:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by name using Comparator (alphabetically)
        Collections.sort(students, new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return s1.name.compareTo(s2.name);
            }
        });

        System.out.println("\nSorted by name:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
