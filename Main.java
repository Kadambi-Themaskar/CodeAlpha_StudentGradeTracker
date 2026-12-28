import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many students? ");
        int n = sc.nextInt();
        sc.nextLine();

        double highest = 0;
        double lowest = 100;
        double sumAverage = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("\nStudent " + i);

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter Maths marks: ");
            int maths = sc.nextInt();

            System.out.print("Enter Science marks: ");
            int science = sc.nextInt();

            System.out.print("Enter English marks: ");
            int english = sc.nextInt();
            sc.nextLine();

            int total = maths + science + english;
            double average = total / 3.0;

            char grade;
            if (average >= 90) {
                grade = 'A';
            } else if (average >= 80) {
                grade = 'B';
            } else if (average >= 70) {
                grade = 'C';
            } else if (average >= 60) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            System.out.println("Name: " + name);
            System.out.println("Total: " + total);
            System.out.println("Average: " + average);
            System.out.println("Grade: " + grade);

            if (average > highest) {
                highest = average;
            }
            if (average < lowest) {
                lowest = average;
            }
            sumAverage = sumAverage + average;
        }

        System.out.println("\n--- Summary ---");
        System.out.println("Highest Average: " + highest);
        System.out.println("Lowest Average: " + lowest);
        System.out.println("Class Average: " + (sumAverage / n));
    }
}