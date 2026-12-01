import java.util.Scanner;

public class perfectnumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int sum=0;
        for(int i=1;i<=num1;i++){
            if(num1%i==0){
                sum=sum+i;

            }
        }
        System.out.println(sum);
    }
    
}
