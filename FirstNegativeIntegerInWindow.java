import java.util.*;

public class FirstNegativeIntegerInWindow {

    // Method to find the first negative integer in every window of size k
    public static List<Integer> firstNegative(int[] arr, int k) {

        Deque<Integer> dq = new ArrayDeque<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            if (arr[i] < 0) {
                dq.offerLast(i);
            }
        }

        if (dq.size() == 0) {
            ans.add(0);
        } else {
            ans.add(arr[dq.peekFirst()]);
        }

        // Step 2: Process the remaining window

        for (int i = k; i < arr.length; i++) {
            while(!dq.isEmpty()&&dq.peekFirst()<=i-k) {
                dq.pollFirst();

            }
            if (arr[i] < 0) {
                dq.offerLast(i);
            }
            if (dq.size() == 0) {
                ans.add(0);
            } else {
                ans.add(arr[dq.peekFirst()]);
            }

        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = { 12, -1, -7, 8, -15, 30, 16, 28 };
        int k = 3;

        List<Integer> result = firstNegative(arr, k);

        System.out.println(result);
    }
}