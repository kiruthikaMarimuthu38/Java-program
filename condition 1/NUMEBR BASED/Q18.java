import java.util.*;
public class Q18{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>=0 && a<10){
            System.out.print("SINGLE DIGIT");
        }
        else if(a>=10 && a<100){
            System.out.print("DOUBLE DIGIT");
        }
        else{
            System.out.print("THREE DIGIT");
        }

    }
}