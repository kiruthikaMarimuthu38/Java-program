import java.util.*;
public class Q13{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a==0){
            System.out.println("The number is zero");
        }
        else if(a<0){
            System.out.print("Negative");
        }
        else{
            System.out.print("positive");
        }

    }
}