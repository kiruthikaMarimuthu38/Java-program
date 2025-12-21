import java.util.*;
public class QG2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(((a*a + b*b == c*c) ||
            (b*b + c*c == a*a) ||
            (a*a + c*c == b*b)) ){
            System.out.println(" right angled tirangle");
        }
        else{
            System.out.print("not");
        }

    }
}