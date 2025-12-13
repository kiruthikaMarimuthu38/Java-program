import java.util.*;
public class Q9{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int oamt=sc.nextInt();
        int interest=sc.nextInt();
        int time=sc.nextInt();
        int a=(oamt*interest*time)/100;
        System.out.println(a);

    }
}