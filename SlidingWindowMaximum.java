import java.util.*;

public class SlidingWindowMaximum {

    // Method to find the first negative integer in every window of size k
    public static List<Integer> maxSlidingWindow(int[] arr, int k) {

        Deque<Integer> dq = new ArrayDeque<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < k; i++) {

            int element = arr[i];

            while (!dq.isEmpty() && dq.peekLast() < element){
                dq.pollLast();
            }
            dq.offerLast(i);      
        } 


        return ans; 
    }

    public static void main(String[] args) {

        int[] arr = { 1, 3, -1, -3, 5, 3, 6, 7 };
        int k = 3;

        List<Integer> result = maxSlidingWindow(arr, k);

        System.out.println(result);
    }
}