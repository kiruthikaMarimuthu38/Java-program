import java.util.*;
public class QG6{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        if(a==b && b==c && d==a){
            System.out.println("valid square");
        }
        else if(a+b==c+d || a+c==b+d || b+c==a+d){
            System.out.print("Rectangle");
        }

    }
}