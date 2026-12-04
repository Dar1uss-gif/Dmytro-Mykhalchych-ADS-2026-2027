package sorting;

class ArrayBub {
    private final long[] values;
    private int elementCount;

    public ArrayBub(int max) {
        values = new long[max];
        elementCount = 0;
    }

    public void insert(long value) {
        values[elementCount] = value;
        elementCount++;
    }

    public void display() {
        for (int index = 0; index < elementCount; index++) {
            System.out.print(values[index] + " ");
        }
        System.out.println("");
    }

    public void bubbleSort() {
        for (int end = elementCount - 1; end > 1; end--) {
            for (int start = 0; start < end; start++) {
                if (values[start] > values[start + 1]) {
                    swap(start, start + 1);
                }
            }
        }
    }

    private void swap(int one, int two) {
        long temporary = values[one];
        values[one] = values[two];
        values[two] = temporary;
    }
}

public class BubbleSortDemo {
    public static void main(String[] args) {
        int maxSize = 100;
        ArrayBub arr;
        arr = new ArrayBub(maxSize);

        arr.insert(77);
        arr.insert(99);
        arr.insert(44);
        arr.insert(55);
        arr.insert(22);
        arr.insert(88);
        arr.insert(11);
        arr.insert(00);
        arr.insert(66);
        arr.insert(33);

        arr.display();
        arr.bubbleSort();
        arr.display();
    }
}