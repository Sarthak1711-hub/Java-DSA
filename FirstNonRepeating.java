import java.util.ArrayDeque;
import java.util.Deque;

public class FirstNonRepeating {

    Deque<Character> q;
    int[] freq;

    public FirstNonRepeating() {
        q = new ArrayDeque<>();
        freq = new int[26];
    }

    public void addChar(char ch) {
        // step 1: update the frequency of the character
        freq[ch - 'a']++;

        // step 2: add the character in the ch queue
        q.offer(ch);

        // step 3: remove all the characters who have frequency more than 1 from the
        // queue going from left to right
        while (!q.isEmpty()) {
            if (freq[q.peek() - 'a'] > 1) {
                q.poll();
            } else {
                break;
            }
        }
    }

    public char getFirstNonRepeating() {

        if (!q.isEmpty()) {
            return q.peek();
        } else {

            return '-';
        }

    }

    public static void main(String[] args) {

        FirstNonRepeating obj = new FirstNonRepeating();

        String stream = "application";

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < stream.length(); i++) {

            char ch = stream.charAt(i);

            obj.addChar(ch);

            result.append(obj.getFirstNonRepeating());
        }

        System.out.println("Input: " + stream);
        System.out.println("Output: " + result);
    }
}
