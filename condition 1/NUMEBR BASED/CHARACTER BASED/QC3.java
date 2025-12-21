import java.util.*;
public class QC3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);

        if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
            System.out.println("alpha");
        }
        else{
            System.out.print("not an alpha");
        }

    }
}