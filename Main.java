import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Student> students = List.of(
            new Student(101, "Arun", 85),
            new Student(102, "Priya", 92),
            new Student(103, "Kumar", 45)
        );

        System.out.println("STUDENT RECORD APPLICATION");

        for (Student s : students) {
            System.out.println(
                s.id() + " - " + s.name() + " - " + s.marks()
            );
        }

        // New feature
        System.out.println("\nPASSED STUDENTS");

        for (Student s : students) {
            if (s.marks() >= 50) {
                System.out.println(s.name() + " - " + s.marks());
            }
        }
    }
}