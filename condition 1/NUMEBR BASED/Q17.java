import java.util.*;
public class Q17{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=a%10;
        int d=b%10;


        if(c==d){
            System.out.println("Same last digit");
        }
        else{
            System.out.print("No");
        }

    }
}