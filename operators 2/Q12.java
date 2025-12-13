import java.util.*;
public class Q12{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int volume=a*a*a;
        int area=6*a*a;
        int peri= 12*a;
        System.out.println("volume:"+volume);
        System.out.println("area:"+area);
        System.out.println("perimeter:"+peri);
    }
}