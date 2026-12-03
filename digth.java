public class digth {
    public static void main(String[] args) {
    int num = 999;

        String digit = String.valueOf(num);
        int lengt = digit.length();

        System.out.println(digit.charAt(0));          
        System.out.println(digit.charAt(lengt - 1)); 
    }
    
}
