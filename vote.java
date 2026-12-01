import java.util.Scanner;

public class vote {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the age");
        int age=sc.nextInt();
        if(age>= 18){
            System.out.println("person can vote"+age);
        }
        else{
            System.out.println("person can not  vote"+age);
        }
    }
    
}
