import java.util.*;
public class QS2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        switch(a/10){
            case 10:
                case 9:
                    {
                        System.out.print("A");break;
                    }
            case 8:
                case 7:
                    {
                        System.out.print("B");break;
                    }
            case 6:
                case 5:
                    {
                        System.out.print("C");break;
                    }
           default:
           System.out.print("fail");

        }
    }
}