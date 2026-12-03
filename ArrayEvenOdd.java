public class ArrayEvenOdd {
    public static void main(String[] args) {
        int arr[] ={1,2,3,4,5,6};
        int evenCont=0;
        int oddCont=0;
        try {
             for(int i=0;i<=arr.length;i++){
            if(arr[i]%2==0){
                evenCont=evenCont+1;
                
            }
            else{
                oddCont=oddCont+1;
            }
        }
        System.out.println(evenCont);
        System.out.println(oddCont);
        } catch (Exception e) {
            System.out.println("error"+e);
        }
       
    }
    
}
