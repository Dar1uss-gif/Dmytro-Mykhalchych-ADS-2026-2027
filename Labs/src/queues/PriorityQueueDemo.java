package queues;

class PriorityQ {
    private final int capacity;
    private final long[] items;
    private int itemCount;

    public PriorityQ(int size) {
        capacity = size;
        items = new long[capacity];
        itemCount = 0;
    }

    public void insert(long item) {
        int position = itemCount - 1;
        while (position >= 0 && item > items[position]) {
            items[position + 1] = items[position];
            position--;
        }
        items[position + 1] = item;
        itemCount++;
    }

    public long remove() {
        return items[--itemCount];
    }

    public long peekMin() {
        return items[itemCount - 1];
    }

    public boolean isEmpty() {
        return itemCount == 0;
    }

    public boolean isFull() {
        return itemCount == capacity;
    }
}

public class PriorityQueueDemo {
    public static void main(String[] args) {
        PriorityQ thePQ = new PriorityQ(5);
        thePQ.insert(30);
        thePQ.insert(50);
        thePQ.insert(10);
        thePQ.insert(40);
        thePQ.insert(20);

        while (!thePQ.isEmpty()) {
            long item = thePQ.remove();
            System.out.print(item + " ");
        }
        System.out.println("");
    }
}