import java.util.*;
class CountFrequencyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of an array: ");
        for(int i=0;i<n; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        Map<Integer, Integer> mpp = new HashMap<>();
        for(int i =0; i<n; i++){
            mpp.put(arr[i], mpp.getOrDefault(arr[i],0)+1);
        }
        
        for(Map.Entry<Integer, Integer>mp: mpp.entrySet()){
               System.out.println(mp.getKey() + " " + mp.getValue());
        }
        sc.close();

    }
}
