import java.util.Scanner;
class reversenum {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
			int num = sc.nextInt();
			String str="";
			while(num>0){
			    str+=num%10+" ";
			    num=num/10;
			}
			System.out.println(str);
		}
    }      
}