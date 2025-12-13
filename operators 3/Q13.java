import java.util.*;
public class Q13{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int cost=sc.nextInt();
        float buy=sc.nextInt();
        System.out.print((buy%3==0)?cost*3:cost*buy);

    }
}