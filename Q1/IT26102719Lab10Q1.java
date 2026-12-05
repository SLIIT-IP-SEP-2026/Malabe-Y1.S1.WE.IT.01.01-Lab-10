import java.util.Scanner;

public class IT26102719Lab10Q1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a mark (0 - 100): ");
        double mark = scanner.nextDouble();

        // Part (a): Validate mark range
        assert (mark >= 0 && mark <= 100) : "Invalid Mark";
        System.out.println("Mark is Validated");

        // Part (b): Determine letter grade
        char grade;
        if (mark >= 75) {
            grade = 'A';
        } else if (mark >= 60) {
            grade = 'B';
        } else if (mark >= 50) {
            grade = 'C';
        } else if (mark >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // Verify assigned grade using assertion
        boolean isGradeCorrect =
                (mark >= 75 && grade == 'A') ||
                (mark >= 60 && mark < 75 && grade == 'B') ||
                (mark >= 50 && mark < 60 && grade == 'C') ||
                (mark >= 40 && mark < 50 && grade == 'D') ||
                (mark < 40 && grade == 'F');

        assert isGradeCorrect : "Incorrect Grade Assigned";

        System.out.println("Grade: " + grade);

        scanner.close();
    }
}