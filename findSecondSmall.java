import java.util.*;
class findSecondSmall {
    private static int find2Small(int n , int[] arr){
         int small = Integer.MAX_VALUE;
         int small2 = Integer.MAX_VALUE;

        
        for(int i=0;i<n; i++){
           if(arr[i]< small ){
            small2 = small ;
            small = arr[i];
           }else if(arr[i]<small2 && arr[i]!=small){
            small2 = arr[i];
           }
        }
        return small2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print(find2Small(n , arr));
        sc.close();
    }
}
