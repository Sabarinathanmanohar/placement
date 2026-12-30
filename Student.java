package day7;

public class Student {
	String name;
	int rollno;
	int age;
	String department;
	int[] mark;
	int average1;
	Student(String n){
		this.name=n;
		this.rollno=54;
		this.age=20;
		this.department="IT";
		this.mark=new int[] {10,80,30,90,90};
	}
	Student(String n,int roll){
		this.name=n;
		this.rollno=roll;
		this.age=20;
		this.department="IT";
		this.mark=new int[] {10,80,30,90,90};
	}
	Student(String n,int roll,Student obj2){
		this.name=n;
		this.rollno=roll;
		this.age=obj2.age;
		this.department="Ece";
		this.mark=new int[] {10 ,80,000,90,90};
	}
	int average(){
		int sum=0;
		for(int i=0;i<mark.length;i++) {
			sum+=mark[i];
		}
		average1=sum/mark.length;
		return average1;
	}
	void display() {
		System.out.println("name: "+name);
		System.out.println("rollno: "+rollno);
		System.out.println("age: "+age);
		System.out.println("department: "+department);
		System.out.println("Average: "+average());
	}

}
