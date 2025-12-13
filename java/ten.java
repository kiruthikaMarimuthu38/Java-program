import java.util.Scanner;
public class ten{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int start=a/100;
        int last=a%10;
        System.out.println(start+last);
    }
}