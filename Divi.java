import java.util.Scanner;

public class Divi {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        if(num%5==0 && num%11==0){
            System.out.println(" divisible both 5 and 11");
        } 
        else{
            System.out.println(" divisible not both 5 and 11");
        }
    }
    
}
