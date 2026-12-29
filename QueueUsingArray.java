public class QueueUsingArray {

    static class Queue {
        int rear;
        int front;
        int size;
        int capacity;
        int[] arr;

        Queue(int n) {
            rear = -1;
            front = 0;
            size = 0;
            capacity = n;
            arr = new int[capacity];
        }

        void enqueue(int data) {

            if(rear==capacity-1){
                System.out.println("Queue is full");
                return;
            }
            rear++;
            arr[rear] = data;
            size++;

        }

        int dequeue() {

            if (isEmpty()) {
                return -1;
            }

            int removedValue = arr[front];
            arr[front] = -1;
            front++;
            size--;

            return removedValue;

        }

        int peek() {
            if (isEmpty()) {
        return -1;
    }


            return arr[front];

        }

        boolean isEmpty() {

            if (size == 0) {
                return true;
            } else {
                return false;
            }

        }

        int size() {

            return size;

        }
    }

    public static void main(String[] args) {

        Queue q = new Queue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Removed: " + q.dequeue());
        System.out.println("Front: " + q.peek());
        System.out.println("Size: " + q.size());
        System.out.println("Is empty?: " + q.isEmpty()); 
        
    }
}