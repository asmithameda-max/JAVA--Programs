package BASICPROGS;
import java.util.*;

public class Student {
    int id, year;
    float cgpa;
    String name, dept;
    static String university = "Amrita";

    void setDetails(int a, String n, String d, int y, float c) {
        id = a;
        name = n;
        dept = d;
        year = y;
        cgpa = c;
    }

    void displayDetails() {
        System.out.println("ID= " + id);
        System.out.println("NAME= " + name);
        System.out.println("CGPA= " + cgpa);
        System.out.println("DEPARTMENT= " + dept);
        System.out.println("YEAR= " + year);
        System.out.println("UNIVERSITY NAME= " + university);
    }

    void calculateGrade() {
        if (cgpa > 9.0f)
            System.out.println("Grade O");
        else if (cgpa > 8.0 && cgpa <= 9.0f)
            System.out.println("Grade A+");
        else if (cgpa > 7.0 && cgpa <= 8.0f)
            System.out.println("Grade A");
        else
            System.out.println("Grade B");
    }

    void examEligibility(float att) {
        if (att >= 75.0f)
            System.out.println("Status=Eligible for Exam");
        else
            System.out.println("Status=Not Eligible for Exam");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();
        System.out.println("Enter Student id, name, dept, year, cgpa:");
        s1.setDetails(sc.nextInt(), sc.next(), sc.next(), sc.nextInt(), sc.nextFloat());
        s1.displayDetails();
        s1.calculateGrade();
        System.out.println("Enter Student Attendance Percentage:");
        s1.examEligibility(sc.nextFloat());
        sc.close();
    }
}
