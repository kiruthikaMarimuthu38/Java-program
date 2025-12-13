import java.util.*;
public class Q13{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double l=sc.nextInt();
        double h=sc.nextInt();
        double w=sc.nextInt();
        double surface=2*l*h*w;
        double volume=l*h*w;
        
        System.out.println("surface:"+surface);
        System.out.println("volume:"+volume);
    }
}