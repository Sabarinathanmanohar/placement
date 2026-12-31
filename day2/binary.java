import java.util.Scanner;
class main{
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        String str="";
        while(num>0){
            str=num%2+str;
            num=num/2;
        }
        System.out.println(str);
        System.out.println(Integer.toBinaryString(num));
    }
}