import java.util.Scanner;

class nthlargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s="";
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int pre_max=Integer.MAX_VALUE;
        int k = sc.nextInt();
        for (int j=0;j<k;j++){
            int max = Integer.MIN_VALUE;
            for (int l = 0; l < n; l++) {
                 if(arr[l]>=pre_max){
                     if(arr[l]==pre_max){
                         s+=" "+arr[l];
                     }
                    
                 }
                else{
                    if(arr[l]>max){
                        max=arr[l];
                    }
                }
                
        }
            pre_max=max;
            
        }
        s+=" "+pre_max;
        System.out.println(s);
    }
}