import java.util.Scanner;

public class week {
    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        System.out.println("enter the op");
        int op=sc.nextInt();
        switch (op) {
            case 1:
                System.out.println( "Monday");

                break;
            case 2:
                System.out.println("Tuesday");
            case 3:
                System.out.println("wed");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Saturday");
                break;
            case 6:
                System.out.println("sunday");
                break;
            default:
                break;
        }
    }
    
}
