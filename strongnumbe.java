import java.util.Scanner;

public class strongnumbe {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int sum=0;
        int temp=num1;
      while (temp > 0) {
            int digit = temp % 10;
            int fact = 1;

            for (int i = 1; i <= digit; i++) {
                fact *= i;
            }

            sum += fact;
            temp /= 10;
        }
        if(sum ==num1){
            System.out.println("is strong num");
        }
        else{
            System.out.println("is not strong num");
        }
    }
}
