import java.util.*;
public class QC2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);

        if(ch>='a' && ch<='z'){
            System.out.println("lowercase");
        }
        else if(ch>='A' && ch<='Z'){
            System.out.print("Uppercase");
        }
        else if(Character.isDigit(ch)){
            System.out.print("digit");
        }
        else{
            System.out.print("Special symbol");
        }

    }
}