import java.util.*;
public class Rotateleft {
    private static void reverse(int[] arr , int start, int end){
         while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
            
         }
    }
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the size of an array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of an array: ");
        for(int i=0;i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter K value to rotate: ");
        int k = sc.nextInt();
        reverse(arr, 0,k-1);
        reverse(arr, k,n-1);
        reverse(arr, 0,n-1);
        for(int i=0; i< n; i++){
            System.out.print(arr[i]+ "  ");
        }
        sc.close();
    }
}
