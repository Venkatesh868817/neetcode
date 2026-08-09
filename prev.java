import java.util.*;

class prev {

    /*
     * You are given an array of integers, arr,
     * and an integer k. Your task is to find and print the maximum number in
     * each contiguous window of size k.
     * Sample test case 1:
     * Input:
     * arr = [1, 3, -1, -3, 5, 3, 6, 7] k=3
     * Output:
     * [3, 3, 5, 5, 6, 7]
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        int[] ans = new int[arr.length - k + 1];
        int max = 0;
        for (int i = 0; i < arr.length - k + 1; i++) {
            max = arr[i];
            for (int j = i; j < i + k; j++) {
                if (arr[j] > max) {
                    max = arr[j];
                }
            }
            ans[i] = max;

        }
        for (int num : ans) {
            System.out.print(num + " ");
        }
        sc.close();
    }
}