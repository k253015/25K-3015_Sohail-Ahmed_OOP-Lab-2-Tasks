package Lab2Tasks;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int numStudents = sc.nextInt();

        double totalMarks = 0;
        int passCount = 0;
        int failCount = 0;

        for (int i = 1; i <= numStudents; i++) {
            System.out.print("Enter marks for student " + i + ": ");
            double marks = sc.nextDouble();
            totalMarks += marks;

            if (marks >= 60) {
                passCount++;
            } else {
                failCount++;
            }
        }

        double average = totalMarks / numStudents;
        System.out.println("\n=====[ Grade Summary ]=====");
        System.out.println("Average Marks: " + average);
        System.out.println("Students Passed: " + passCount);
        System.out.println("Students Failed: " + failCount);
    }
}
