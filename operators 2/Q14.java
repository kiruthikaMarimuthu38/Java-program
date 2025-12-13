import java.util.*;
public class Q14{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double r=sc.nextInt();
        double surface=4*3.14*(r*r);
        double volume=(4/3)*3.14*(r*r);
        
        System.out.println("surface:"+surface);
        System.out.println("volume:"+volume);
    }
}