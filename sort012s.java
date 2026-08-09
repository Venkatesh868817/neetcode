import java.util.*;
class sort012s{
   
    private static void sorter012s(int n , int[] arrr){
     int low = 0; 
     int mid = 0;
     int high = n-1;
     while(mid<=high){
        if(arrr[mid ]==0){
            
            int temp = arrr[low ];
            arrr[low ]  = arrr[mid];
            arrr[mid] = temp;
            low++;
            mid++;
        }else if(arrr[mid ]==1){
            mid++;
        }else{
        
            int temp  = arrr[mid ]; 
            arrr[mid] = arrr[high];
            arrr[high] = temp;
            high--;

        }
     }
     
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size of an array : ");
        int n = sc.nextInt();
        int[] arrr = new int[n];
        for(int i =0; i<n ;i++){
            arrr[i] = sc.nextInt();
        }
        sorter012s(n ,arrr);
        for(int i =0; i<n ;i++){
        System.out.print(arrr[i]);
     }
        sc.close();

    }
}