import java.util.*;
public class QY3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=a%100;
        int c=a/100;
        if(b==c){
            System.out.print("equal");
        }
        else{
            System.out.print("not equal");
        }
        }

    }