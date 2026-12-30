package day7;

public class Studentobj {
	
	public static void main(String[] args) {
		Student obj1=new Student("Sabarinathan");
		Student obj2=new Student("Sabarinathan",78);
		Student obj3=new Student("Sabarinathan",78,obj2);
		obj1.display();
		System.out.println();
		obj2.display();
		System.out.println();
		obj3.display();
		System.out.println();
		obj1.name="pranesh";
		obj1.rollno=44;
		obj1.age=18;
		obj1.department="IT";
		obj1.mark=new int[] {10,20,30,40,50};
		
		obj1.display();
		
		

	}
}
