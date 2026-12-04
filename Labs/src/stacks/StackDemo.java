package stacks;
class StackX {
    private final int capacity;
    private final long[] storage;
    private int topIndex;

    public StackX(int s) {
        capacity = s;
        storage = new long[capacity];
        topIndex = -1;
    }

    public void push(long j) {
        storage[++topIndex] = j;
    }

    public long pop() {
        return storage[topIndex--];
    }

    public long peek() {
        return storage[topIndex];
    }

    public boolean isEmpty() {
        return topIndex == -1;
    }

    public boolean isFull() {
        return topIndex == capacity - 1;
    }
}

public class StackDemo {
    public static void main(String[] args) {
        StackX theStack = new StackX(10);
        theStack.push(20);
        theStack.push(40);
        theStack.push(60);
        theStack.push(80);

        while (!theStack.isEmpty()) {
            long value = theStack.pop();
            System.out.print(value);
            System.out.print(" ");
        }
        System.out.println("");
    }
}