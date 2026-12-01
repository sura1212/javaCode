import java.util.Scanner;
class Base{
    Scanner sc=new Scanner(System.in);
    void display(){
         
        int id=sc.nextInt();
        String name=sc.next();
        String dep=sc.next();
        System.out.println("id="+id + "name="+name + "dep="+dep);
        System.out.println("enter the num");
        int num1=sc.nextInt();
        System.out.println("enter the num2");
        int num2=sc.nextInt();
        System.out.println("sum="+(num1+num2));
        System.out.println("add="+(num1+num2));
        System.out.println("sub="+(num1-num2));
        System.out.println("muti="+(num1*num2));
        System.out.println("divid="+num1/num2);
        


    }
    void  arearectangle(int l,int b){
        int arearectangle=l*b;
        System.out.println(" area rectangle="+arearectangle);
    }
    void areacircle(int r){
        double area=3.14*r;
        System.out.println("area="+area);
    }
    void Fahrenheit(double cel){
        System.out.println("Fahrenheit="+((cel*1.8)+32));
    }
    void  Swap(int a,int b){
      int c=a;
      a=b;
      b=c;
      System.out.println(a );
      System.out.println(b);

        
    }
    void swapNum(int  a,int b){
        a=a+b;
        b=a+b;
        a=a-b;
        System.out.println(a);
        System.out.println(b);
    }
    void calculate(int a,int b){
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);
        System.out.println(a*b*b);
    }
    void average(int a,int b,int c,int d,int e){
        int sum =a+b+c+d+e;
        System.out.println("avger"+(sum/5));
    }
    }


public class print {
    public static void main(String[] args) {
        Base b=new Base();
        b.display();
        b.arearectangle(12, 6);
        b.areacircle(13);
        b.Fahrenheit(32.00);
        b.Swap(12, 6);
        b.swapNum(12, 6);
        b.calculate(12, 6);
        b.average(1, 2, 3, 4, 5);



    }
    
}
