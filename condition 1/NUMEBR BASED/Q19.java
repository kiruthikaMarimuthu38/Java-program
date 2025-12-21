import java.util.*;
public class Q19{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=a*b;
        if(c>0){
            System.out.println("The number is positive");
        }
        else if(c<0){
            System.out.print("The number is negative");
        }
        else{
            System.out.print("Zero");
        }

    }
}