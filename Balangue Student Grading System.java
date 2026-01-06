import java.util.Scanner;

class Student {
    String name;
    String id;
    double avg;
    String remark;
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static Student[] students = new Student[100];
    static int count = 0;

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n     STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("   ====================================");
            System.out.println("     1. Add Student");
            System.out.println("     2. View All Students");
            System.out.println("     3. Exit");
            System.out.println("   ====================================");
            
            
            System.out.print("     Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    System.out.println("Program terminated.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void addStudent() {
        if (count >= students.length) {
            System.out.println("Student list is full.");
            return;
        }

        Student s = new Student();

        System.out.print("     Enter ID Number: ");
        s.id = sc.nextLine();

        System.out.print("     Enter Name: ");
        s.name = sc.nextLine();

        double total = 0;
        for (int i = 1; i <= 3; i++) {
            double grade;
            while (true) {
                System.out.print("     Enter grade for subject " + i + ": ");
                grade = sc.nextDouble();
                if (grade >= 0 && grade <= 100) break;
                System.out.println("     Grade must be between 0 and 100.");
            }
            total += grade;
        }
        sc.nextLine();

        s.avg = total / 3;
        s.remark = getRemark(s.avg);

        students[count] = s;
        count++;

        System.out.println("     Student added successfully.");
    }

    static String getRemark(double avg) {
        if (avg >= 90) return "Excellent";
        else if (avg >= 80) return "Very Good";
        else if (avg >= 70) return "Good";
        else if (avg >= 60) return "Needs Improvement";
        else return "     Fail";
    }

    static void viewStudents() {
        System.out.println("\n-----------------------------------------------------");
        System.out.printf("%-10s %-20s %-10s %-15s%n", "ID", "Name", "Average", "Remark");
        System.out.println("-----------------------------------------------------");

        for (int i = 0; i < count; i++) {
            Student s = students[i];
            System.out.printf(
                "%-10s %-20s %-10.2f %-15s%n",
                s.id, s.name, s.avg, s.remark
            );
        }

        System.out.println("-----------------------------------------------------");
    }
}