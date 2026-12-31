import java.util.Scanner;
class oddeven{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i=0;i<2;i++){
            if(i==0){
                System.out.print("Odd numbers:");
            }
            else{
                System.out.print(" Even numbers:");
            }
            for(int j=1;j<=n;j++){
                if(i==0){
                    if(j%2!=0){
                        System.out.print(" "+j);
                    }
                }
                else{
                    if(j%2==0){
                        System.out.print(" "+j);
                        
                    }
                }
                
            }
            if(i==0){
            System.out.print(", ");}
        }
    }
}