import java.util.*;
public class QG3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();

        if(x>0 && y>0){
            System.out.println("1st");
        }
        else if(x<0 && y>0){
            System.out.print("2nd");
        }
        else if(x<0 && y<0){
            System.out.print("3rd");
        }
        else if(x>0 && y<0)
            {
            System.out.print("4th");
        }
        else{
            System.out.print("center");
        }

    }
}