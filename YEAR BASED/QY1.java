import java.util.*;
public class QY1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a%4==0 && a%100!=0){
            System.out.print("leap year");
        }
        else{
            System.out.print("not a leap year");
        }
        }

    }