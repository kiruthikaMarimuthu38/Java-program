import java.util.*;
public class QY4{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int d=a%10;
        int c=b%10;
        if(d==c){
            System.out.print("equal");
        }
        else{
            System.out.print("not equal");
        }
        }

    }