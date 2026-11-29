import java.util.*;

public class RecentCounter {

    Queue<Integer> queue;

    public RecentCounter() {
        queue = new LinkedList<>();
    }

    public int ping(int t) {
        queue.offer(t);
        
        while (!queue.isEmpty() && queue.peek() < t - 3000) {
            queue.poll();
        }
        
        return queue.size();
    }

    public static void main(String[] args) {

        RecentCounter recentCounter = new RecentCounter();

        System.out.println("No.of requests in the queue are: " + recentCounter.ping(1));
        System.out.println("No.of requests in the queue are: " + recentCounter.ping(100));
        System.out.println("No.of requests in the queue are: " + recentCounter.ping(3001));
        System.out.println("No.of requests in the queue are: " + recentCounter.ping(3002));

    }
}
