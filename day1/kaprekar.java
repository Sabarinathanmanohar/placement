import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sq = n * n;
        int temp = n, count = 0;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        int divisor = (int)Math.pow(10, count);

        int right = sq % divisor;
        int left = sq / divisor;

        if (left + right == n)
            System.out.println("Kaprekar Number");
        else
            System.out.println("Not Kaprekar Number");
    }
}