import java.util.Scanner;

class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentCount = sc.nextInt();
        sc.nextLine(); // buffer clear

        for (int s = 0; s < studentCount; s++) {

            System.out.println("\n===== Student " + (s + 1) + " =====");

            System.out.print("Enter Student Name: ");
            String studentName = sc.nextLine();

            System.out.print("Enter number of subjects: ");
            int subjects = sc.nextInt();

            String[] subjectName = new String[subjects];
            int[] marks = new int[subjects];

            int totalMarks = 0;
            int highest = Integer.MIN_VALUE;
            int lowest = Integer.MAX_VALUE;

            sc.nextLine(); // buffer clear

            for (int i = 0; i < subjects; i++) {

                System.out.print("\nEnter Subject " + (i + 1) + " Name: ");
                subjectName[i] = sc.nextLine();

                while (true) {
                    System.out.print("Enter marks for " + subjectName[i] + " (0-100): ");
                    marks[i] = sc.nextInt();

                    if (marks[i] >= 0 && marks[i] <= 100) {
                        totalMarks += marks[i];

                        // highest & lowest check
                        if (marks[i] > highest) {
                            highest = marks[i];
                        }
                        if (marks[i] < lowest) {
                            lowest = marks[i];
                        }

                        break;
                    } else {
                        System.out.println("Invalid Marks! Enter between 0 to 100.");
                    }
                }
                sc.nextLine(); // buffer clear
            }

            double average = (double) totalMarks / subjects;
            String grade;

            if (average >= 90)
                grade = "A+";
            else if (average >= 80)
                grade = "A";
            else if (average >= 70)
                grade = "B";
            else if (average >= 60)
                grade = "C";
            else if (average >= 50)
                grade = "D";
            else
                grade = "F";

            // ===== RESULT OUTPUT =====

            System.out.println("\n===========================================");
            System.out.println("              RESULT SHEET                 ");
            System.out.println("===========================================");
            System.out.println("Student Name : " + studentName);
            System.out.println("-------------------------------------------");
            System.out.printf("%-20s %-10s\n", "Subject", "Marks");
            System.out.println("-------------------------------------------");

            for (int i = 0; i < subjects; i++) {
                System.out.printf("%-20s %-10d\n", subjectName[i], marks[i]);
            }

            System.out.println("-------------------------------------------");
            System.out.println("Total Marks : " + totalMarks);
            System.out.printf("Average     : %.2f\n", average); // ✅ changed
            System.out.println("Highest     : " + highest);     // ✅ added
            System.out.println("Lowest      : " + lowest);      // ✅ added
            System.out.println("Grade       : " + grade);
            System.out.println("===========================================");
        }

        System.out.println("\nThank You! Program Ended.");
        sc.close();
    }
}
