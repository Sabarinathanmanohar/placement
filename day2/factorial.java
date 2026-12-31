import java.util.Scanner;
class Main{
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String str =sc.nextLine();
        String[] arr = str.split(" ");
        int fact=1;
        int sum=0;
        
        for(int i=0;i<n;i++){
            for(int j=2;j<=Integer.parseInt(arr[i]);j++){
                fact=fact*j;
            }
            sum+=fact;
            fact=1;
        
            System.out.print( arr[i] + "! ");
            if(i<n-1){
                System.out.print("+ ");
            }
        }
        System.out.println("= " + sum);

    }
}