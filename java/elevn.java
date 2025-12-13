import java.util.Scanner;
public class elevn{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        a=a/10;
        a=a%10;
        System.out.println(a);
    }
}