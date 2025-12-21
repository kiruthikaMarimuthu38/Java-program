import java.util.*;
public class QY5{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int m=sc.nextInt();
        switch(m){
            case 1:
                case 3:
                    case 5:
                        case 7:
                            case 8:
                                case 10:
                                    case 12:
                                        {
                                            System.out.print("31 days");break;
                                        }
                                        case 4:
                                            case 6:
                                                case 9:
                                                    case 11:
                                                        {
                                                            System.out.print("30 days");break;
                                                        }
                                                        case 2:
                                                            {
                                                                if(a%4==0 && a%100!=0){
                                                                    System.out.print("28 days");break;
                                                                }
                                                                else{
                                                                    System.out.print("29 days");break;
                                                                }
                                                            }


                
        }

    }
}