
public class ValidationTest {
    public static void main(String[] args) {

        Student student = new Student(
            "Calvin", "CIS/CSS/24/005", 85
        );

        System.out.println("INITIAL STUDENT RECORD");
        System.out.println(student);

        System.out.println("\nTESTING INVALID VALUES");

        student.setScore(-10);
        student.setScore(150);
        student.setName("");
        student.setMatricNumber("");

        System.out.println("\nSTUDENT RECORD AFTER VALIDATION");
        System.out.println(student);

        System.out.println("\nTESTING VALID UPDATE");
        student.setScore(95);
        System.out.println(student);
    }
}
