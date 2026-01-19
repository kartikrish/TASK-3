import java.util.Scanner;

public class Main{

    // Check marks are valid or not
    static int inputMarks(Scanner sc) {
        int marks;

        while (true) {
            System.out.print("Enter marks (0 to 100): ");
            marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Wrong marks! Try again.");
                continue; // ask again
            }
            break;
        }
        return marks;
    }

    // Grade using if-else
    static char findGrade(int marks) {
        if (marks >= 90)
            return 'A';
        else if (marks >= 75)
            return 'B';
        else if (marks >= 60)
            return 'C';
        else if (marks >= 40)
            return 'D';
        else
            return 'F';
    }

    // Message using switch
    static String gradeMessage(char grade) {
        switch (grade) {
            case 'A':
                return "Excellent";
            case 'B':
                return "Very Good";
            case 'C':
                return "Good";
            case 'D':
                return "Pass";
            case 'F':
                return "Fail";
            default:
                return "Invalid";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) { // multiple students
            int marks = inputMarks(sc);
            char grade = findGrade(marks);
            String message = gradeMessage(grade);

            System.out.println("\n--- Result ---");
            System.out.println("Marks : " + marks);
            System.out.println("Percentage : " + marks + "%");
            System.out.println("Grade : " + grade);
            System.out.println("Status : " + message);

            System.out.print("\nEnter another student? (y/n): ");
            char choice = sc.next().charAt(0);

            if (choice == 'n' || choice == 'N') {
                break; // stop program
            }
        }

        System.out.println("\nThank you!");
        sc.close();
    }
}