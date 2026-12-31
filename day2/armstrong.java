import java.util.Scanner;
public class armstrong {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a integer: ");
        int num = sc.nextInt();
        int original = num;
        int sum=0;
        while(num>0){
            int rem = num%10;
            sum += rem*rem*rem;
            num = num/10;
        }
        if(sum==original){
            System.out.println("The number is a armstrong.");
        }
        else{
            System.out.println("The number is not a armstrong.");
        }

    }
}