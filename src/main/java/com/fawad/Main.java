package com.fawad;

import com.fawad.model.Student;
import com.fawad.service.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Department: ");
                    String department = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    Student student =
                            new Student(id, name, age, department, email);

                    service.addStudent(student);

                    break;

                case 2:

                    service.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter ID: ");
                    service.searchStudent(sc.nextInt());

                    break;

                case 4:

                    System.out.print("ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String uname = sc.nextLine();

                    System.out.print("New Age: ");
                    int uage = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Department: ");
                    String udept = sc.nextLine();

                    System.out.print("New Email: ");
                    String uemail = sc.nextLine();

                    Student updated =
                            new Student(uid, uname, uage, udept, uemail);

                    service.updateStudent(updated);

                    break;

                case 5:

                    System.out.print("Enter ID: ");
                    service.deleteStudent(sc.nextInt());

                    break;

                case 6:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");

            }

        }

    }

}