package queues;

class Queue {
    private final int capacity;
    private final long[] items;
    private int front;
    private int rear;
    private int itemCount;

    public Queue(int size) {
        capacity = size;
        items = new long[capacity];
        front = 0;
        rear = -1;
        itemCount = 0;
    }

    public void insert(long value) {
        if (rear == capacity - 1) {
            rear = -1;
        }
        items[++rear] = value;
        itemCount++;
    }

    public long remove() {
        long removed = items[front++];
        if (front == capacity) {
            front = 0;
        }
        itemCount--;
        return removed;
    }

    public long peekFront() {
        return items[front];
    }

    public boolean isEmpty() {
        return itemCount == 0;
    }

    public boolean isFull() {
        return itemCount == capacity;
    }

    public int size() {
        return itemCount;
    }
}

public class CircularQueueDemo {
    public static void main(String[] args) {
        Queue theQueue = new Queue(5);
        theQueue.insert(10);
        theQueue.insert(20);
        theQueue.insert(30);
        theQueue.insert(40);

        theQueue.remove();
        theQueue.remove();
        theQueue.remove();

        theQueue.insert(50);
        theQueue.insert(60);
        theQueue.insert(70);
        theQueue.insert(80);

        while (!theQueue.isEmpty()) {
            long n = theQueue.remove();
            System.out.print(n);
            System.out.print(" ");
        }
        System.out.println("");
    }
}