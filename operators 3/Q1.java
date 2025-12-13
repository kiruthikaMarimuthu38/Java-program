import java.util.*;
public class Q1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double prize=sc.nextDouble();
        double dis=sc.nextDouble();
        double disamt=prize*dis/100;
        double finalamt=prize-disamt;
        System.out.println(finalamt);

    }
}