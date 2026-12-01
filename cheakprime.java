import java.util.Scanner;

public class cheakprime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("prime");
        }
        else{
            System.out.println("no a prime");
        }
    }
    
}
