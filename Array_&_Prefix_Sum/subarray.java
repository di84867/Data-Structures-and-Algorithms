import java.util.Scanner;
import java.util.ArrayList;

class Subarray {

    // Make it static so we can call it from main without an instance
    public static void printSubArray(int[] arr, int n) {
        int ans = Integer.MIN_VALUE;           // global max
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int total = 0;
                for (int k = i; k <= j; k++) { // include arr[j]
                    total += arr[k];
                }
                ans = Math.max(ans, total);
            }
        }
        System.out.println(ans);               // print once
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> al = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            al.add(sc.nextInt());
        }

        // Convert List<Integer> → int[]
        int[] arr = al.stream().mapToInt(Integer::intValue).toArray();

        printSubArray(arr, n);
    }
}