import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String[] name = new String[n];
        int[] marks = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            name[i] = sc.next();
            System.out.print("Enter marks of " + name[i] + ": ");
            marks[i] = sc.nextInt();
        }

        int total = 0;
        int highest = marks[0];
        int lowest = marks[0];
        String topper = name[0];

        for (int i = 0; i < n; i++) {
            total = total + marks[i];
            if (marks[i] > highest) {
                highest = marks[i];
                topper = name[i];
            }
            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        double average = (double) total / n;

        System.out.println("\n--- Student Report ---");
        for (int i = 0; i < n; i++) {
            String grade;
            if (marks[i] >= 90) grade = "A";
            else if (marks[i] >= 75) grade = "B";
            else if (marks[i] >= 60) grade = "C";
            else if (marks[i] >= 40) grade = "D";
            else grade = "Fail";

            System.out.println(name[i] + " - " + marks[i] + " marks - Grade " + grade);
        }

        System.out.println("\nAverage Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Topper: " + topper);

        sc.close();
    }
}