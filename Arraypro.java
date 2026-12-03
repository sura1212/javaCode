public class Arraypro {
    public static void main(String[] args) {
        int arr[] ={10,20,30,40,50};
        int lengt=arr.length-1;
        int temp=arr[0];
        arr[lengt]=temp;
        for(int i=0; i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
