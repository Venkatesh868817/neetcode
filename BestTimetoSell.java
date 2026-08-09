import java.util.*;
class BestTimetoSell {

    private static int BestTimetoSelll(int n , int[] arr){
       int maxx= 0;
       int diff =0;
       for(int i =0; i<n; i++){
        for(int j = i+1; j<n; j++){
            if(arr[j]>arr[i]){
                diff = Math.abs(arr[j]-arr[i]);
                maxx = Math.max(maxx, diff);
            }
        }
       }
       return maxx;


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print(BestTimetoSelll(n , arr));
        sc.close();

    }
}
