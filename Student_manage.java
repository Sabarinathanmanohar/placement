
package day7;

import java.util.Scanner;

public class Student_manage {

    int s_id;
    String s_name;
    String dept;
    int mark;

    Student_manage(String name, int id, String dept, int mark) {
        this.s_id = id;
        this.s_name = name;
        this.dept = dept;
        this.mark = mark;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        s_fun obj = new s_fun(sc);

        while (true) {

            System.out.println("\n----- STUDENT MANAGEMENT -----");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    obj.add();
                    break;

                case 2:
                    obj.display();
                    break;

                case 3:
                    System.out.println("Enter student ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    obj.search(id);
                    break;

                case 4:
                    System.out.println("Enter student ID:");
                    id = sc.nextInt();

                    System.out.println("Enter new mark:");
                    int mark = sc.nextInt();
                    sc.nextLine();

                    obj.update(id, mark);
                    break;

                case 5:
                    obj.topper();
                    break;

                case 6:
                    obj.passed();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}

/*package day7;

import java.util.Scanner;

public class Student_manage {
	int s_id;
	String s_name;
	String dept;
	int mark;
	Student_manage(String name,int id,String dept,int mark){
		this.s_id=id;
		s_name=name;
		this.dept=dept;
		this.mark=mark;
	}
	
	
		public static void main(String[] args) {

		    Scanner sc = new Scanner(System.in);
		    s_fun obj = new s_fun(sc);

		    while(true) {

		        System.out.println("\n----- STUDENT MANAGEMENT -----");
		        System.out.println("1. Add Student");
		        System.out.println("2. Display All Students");
		        System.out.println("3. Search Student");
		        System.out.println("4. Update Marks");
		        System.out.println("5. Find Topper");
		        System.out.println("6. Display Passed Students");
		        System.out.println("7. Exit");

		        System.out.println("Enter your choice:");
		        int choice = sc.nextInt();

		        switch(choice) {

		            case 1:
		                obj.add();
		                break;

		            case 2:
		                obj.display();
		                break;

		            case 3:
		                System.out.println("Enter student ID:");
		                int id = sc.nextInt();
		                obj.search(id);
		                break;

		            case 4:
		                System.out.println("Enter student ID:");
		                id = sc.nextInt();

		                System.out.println("Enter new mark:");
		                int mark = sc.nextInt();

		                obj.update(id, mark);
		                break;

		            case 5:
		                obj.topper();
		                break;

		            case 6:
		                obj.passed();
		                break;

		            case 7:
		                System.out.println("Thank you!");
		                return;

		            default:
		                System.out.println("Invalid choice");
		        }
		    }
		}
		
	}*/


