import java.util.Scanner;

class GPACalculator {

    private double totalPoints;
    private int totalHours;

    public GPACalculator() {
        totalPoints = 0;
        totalHours = 0;
    }

    public double getPointsFromGrade(String grade) {

        switch (grade.toUpperCase()) {
            case "A+": return 4.0;
            case "A":  return 3.7;
            case "A-": return 3.4;
            case "B+": return 3.2;
            case "B":  return 3.0;
            case "B-": return 2.8;
            case "C+": return 2.6;
            case "C":  return 2.4;
            case "C-": return 2.2;
            case "D+": return 2.0;
            case "D":  return 1.5;
            case "D-": return 1.0;
            case "F":  return 0.0;
            default:   return -1;
        }
    }

    public double calculateGPA(Scanner input) {

        System.out.print("Enter number of subjects: ");
        int n = input.nextInt();

        totalPoints = 0;
        totalHours = 0;

        for (int i = 1; i <= n; i++) {

            String grade;
            int creditHour;
            double points;

            while (true) {
                System.out.print("Enter grade: ");
                grade = input.next();

                points = getPointsFromGrade(grade);

                if (points != -1)
                    break;
                else
                    System.out.println("Invalid grade! Try again.(A+ , A , A- , B+ , B , B- , C+ , C , C- , D+ , D , D- , F)");
            }

            System.out.print("Enter credit hour: ");
            creditHour = input.nextInt();

            totalPoints += points * creditHour;
            totalHours += creditHour;
        }

        double GPA = totalPoints / totalHours;

        GPA = Math.round(GPA * 100.0) / 100.0;
        System.out.println("GPA = " + GPA);
        getAssessment(GPA);

        return GPA;
    }

    public void calculateCumulativeGPA(Scanner input, double newGPA) {

        System.out.print("Do you have previous GPA? (1 = Yes, 0 = No): ");
        int answer = input.nextInt();

        if (answer == 1) {

            System.out.print("Enter previous GPA: ");
            double oldGPA = input.nextDouble();

            System.out.print("Enter previous total credit hours: ");
            int oldHours = input.nextInt();

            double cumulativeGPA =
                    ((oldGPA * oldHours) + (newGPA * totalHours))
                            / (oldHours + totalHours);

            cumulativeGPA = Math.round(cumulativeGPA * 100.0) / 100.0;

            System.out.println("Cumulative GPA = " + cumulativeGPA);
            getAssessment(cumulativeGPA);
        }
    }

    public void getAssessment(double GPA) {




        if (GPA >= 3.5)
            System.out.println( "\n* Excellent *" );
        else if (GPA >= 3.0)
            System.out.println( "\n* Very Good *" );
        else if (GPA >= 2.5)
            System.out.println( "\n* Good *" );
        else if (GPA >= 2.0)
            System.out.println( "\n* Acceptable *" );
        else if (GPA >= 1.0)
            System.out.println( "\n* Weak *" );
        else
            System.out.println( "\n* Very Weak *" );
    }
}

