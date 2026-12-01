import java.util.Scanner;

public class Bill {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Product Categories:");
        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Grocery");

        System.out.print("Enter category number: ");
        int category = sc.nextInt();

        System.out.print("Enter product amount: ");
        double amount = sc.nextDouble();

        double discount = 0;

        switch (category) {
            case 1:
                discount = amount * 0.10; 
                break;
            case 2:
                discount = amount * 0.20; 
                break;
            case 3:
                discount = amount * 0.05; 
                break;
            default:
                System.out.println("Invalid Category");
                return;
        }

        double finalBill = amount - discount;

        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + finalBill);

    }
    
}
