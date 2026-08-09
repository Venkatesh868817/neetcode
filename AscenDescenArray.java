import java.util.*;
public class AscenDescenArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of an array: ");
        for(int i=0;i<n; i++){
            arr[i] = sc.nextInt();
        }
        int p1 = n/2; 
        int p2 = n-1;
        while(p1<p2){
            int temp = arr[p1];
            arr[p1] = arr[p2];
            arr[p2] = temp;
            p1++;
            p2--;
        }
        for(int i =0; i<n ;i++){
            System.out.print(arr[i]+ " ");
         }
         sc.close();
    }
}
