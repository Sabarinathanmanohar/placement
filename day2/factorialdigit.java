import java.util.Scanner;
class factorialdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int fact = 1;
        int sum=0;
        while (num > 0) {
            int num1= num%10;
            for (int i = 1; i <= num1; i++) {
                fact *= i;
            }
            sum+=fact;
            
            num=num/10;
            fact=1;
        }
        System.out.println(sum);
    }
}