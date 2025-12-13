import java.util.*;
public class Q12{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int cost=sc.nextInt();
        float buy=sc.nextInt();
        System.out.println((buy%3==0)?buy+1:buy);

    }
}