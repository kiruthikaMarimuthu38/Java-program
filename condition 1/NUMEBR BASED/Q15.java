import java.util.*;
public class Q15{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();

        if(a%3==0 && a%7==0){
            System.out.println("The number is divsible by 3 and 7");
        }
        else{
            System.out.print("No");
        }

    }
}