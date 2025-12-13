import java.util.*;
public class Q14{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int cost=sc.nextInt();
        float buy=sc.nextInt();
        System.out.println((buy%5==0)?cost*3:cost*buy);

    }
}