import java.util.Scanner;

public class evenodd {
    public static void main(String[] args) {
        Scanner c=new Scanner(System.in);
        System.out.println("enter the num");
        int num=c.nextInt();
        if(num%2==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }
    
}
