import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("\n**** Welcome to the GPA Calculator Application ****");
        int choice;

        do {
            GPACalculator gpa = new GPACalculator();
            double semesterGPA = gpa.calculateGPA(input);

            gpa.calculateCumulativeGPA(input, semesterGPA);

            System.out.print("Calculate again? (1 = Yes, 0 = No): ");
            choice = input.nextInt();


        } while (choice == 1);
    }
}