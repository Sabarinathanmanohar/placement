
package day7;

import java.util.Scanner;

public class s_fun {

    Student_manage[] stud = new Student_manage[100];

    int high = 0;

    Scanner sc;

    s_fun(Scanner sc) {
        this.sc = sc;
    }


    void add() {

        if (high >= stud.length) {
            System.out.println("Array is full");
            return;
        }

        System.out.println("Enter name:");
        String name = sc.nextLine();

        System.out.println("Enter ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter department:");
        String dept = sc.nextLine();

        System.out.println("Enter marks:");
        int mark = sc.nextInt();
        sc.nextLine();

        if (mark < 0 || mark > 100) {
            System.out.println("Invalid marks");
            return;
        }

        stud[high] = new Student_manage(name, id, dept, mark);

        high++;

        System.out.println("STUDENT ADDED SUCCESSFULLY");
    }

    // SEARCH STUDENT
    void search(int id) {

        for (int i = 0; i < high; i++) {

            if (stud[i].s_id == id) {

                System.out.println("Name: " + stud[i].s_name);
                System.out.println("ID: " + stud[i].s_id);
                System.out.println("Department: " + stud[i].dept);
                System.out.println("Mark: " + stud[i].mark);

                if (stud[i].mark >= 40) {
                    System.out.println("Pass");
                } else {
                    System.out.println("Fail");
                }

                return;
            }
        }

        System.out.println("Student not found");
    }

   
    void update(int id, int mark) {

        if (mark < 0 || mark > 100) {
            System.out.println("Invalid marks");
            return;
        }

        for (int i = 0; i < high; i++) {

            if (stud[i].s_id == id) {

                stud[i].mark = mark;

                System.out.println("Updated successfully");
                System.out.println("Updated mark: " + stud[i].mark);

                return;
            }
        }

        System.out.println("Student not found");
    }

  
    void topper() {

        if (high == 0) {
            System.out.println("No students available");
            return;
        }

        int max_mark = stud[0].mark;
        Student_manage topperobj = stud[0];

        for (int i = 1; i < high; i++) {

            if (stud[i].mark > max_mark) {

                max_mark = stud[i].mark;
                topperobj = stud[i];
            }
        }

        System.out.println("TOPPER DETAILS");

        System.out.println("Name: " + topperobj.s_name);
        System.out.println("ID: " + topperobj.s_id);
        System.out.println("Department: " + topperobj.dept);
        System.out.println("Mark: " + topperobj.mark);
    }

    // DISPLAY ALL STUDENTS
    void display() {

        if (high == 0) {
            System.out.println("No students available");
            return;
        }

        for (int i = 0; i < high; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.println("Name: " + stud[i].s_name);
            System.out.println("ID: " + stud[i].s_id);
            System.out.println("Department: " + stud[i].dept);
            System.out.println("Mark: " + stud[i].mark);
        }
    }

   
    void passed() {

        if (high == 0) {
            System.out.println("No students available");
            return;
        }

        int count = 0;

        for (int i = 0; i < high; i++) {

            if (stud[i].mark >= 40) {

                System.out.println("\nName: " + stud[i].s_name);
                System.out.println("ID: " + stud[i].s_id);
                System.out.println("Department: " + stud[i].dept);
                System.out.println("Mark: " + stud[i].mark);

                count++;
            }
        }

        if (count == 0) {
            System.out.println("No students passed");
        }
    }
}
