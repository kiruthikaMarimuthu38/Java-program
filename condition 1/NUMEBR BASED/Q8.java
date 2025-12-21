import java.util.*;
public class Q8{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=a%10;
        if(b%3==0){
            System.out.println("The number is divsible by 3");
        }
        else{
            System.out.print("No");
        }

    }
}