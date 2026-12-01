import java.util.Scanner;

public class pass {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double marks=sc.nextDouble();
        if(marks>=35.0){
            System.out.println("pass"+marks);
        }
        else{
            System.out.println("faile"+marks);
        }
    }
    
}
