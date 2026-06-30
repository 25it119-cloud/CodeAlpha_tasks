import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("===== Student Grade Tracker =====");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;

        String highestStudent = "";
        String lowestStudent = "";

        for (int i = 1; i <= n; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Grade: ");
            double grade = sc.nextDouble();
            sc.nextLine();

            students.add(new Student(name, grade));

            total += grade;

            if (grade > highest) {
                highest = grade;
                highestStudent = name;
            }

            if (grade < lowest) {
                lowest = grade;
                lowestStudent = name;
            }
        }

        double average = total / n;

        System.out.println("\n=================================");
        System.out.println("       STUDENT REPORT");
        System.out.println("=================================");

        System.out.printf("%-20s %-10s\n", "Name", "Grade");
        System.out.println("---------------------------------");

        for (Student s : students) {
            System.out.printf("%-20s %-10.2f\n", s.name, s.grade);
        }

        System.out.println("---------------------------------");
        System.out.printf("Average Score : %.2f\n", average);
        System.out.printf("Highest Score : %.2f (%s)\n",
                highest, highestStudent);
        System.out.printf("Lowest Score  : %.2f (%s)\n",
                lowest, lowestStudent);

        System.out.println("=================================");

        sc.close();
    }
}