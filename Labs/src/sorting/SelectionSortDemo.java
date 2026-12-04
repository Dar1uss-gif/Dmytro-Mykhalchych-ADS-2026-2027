package sorting;

class ArraySel {
    private final long[] values;
    private int elementCount;

    public ArraySel(int max) {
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

    public void selectionSort() {
        for (int position = 0; position < elementCount - 1; position++) {
            int smallest = position;
            for (int next = position + 1; next < elementCount; next++) {
                if (values[next] < values[smallest]) {
                    smallest = next;
                }
            }
            swap(position, smallest);
        }
    }

    private void swap(int one, int two) {
        long temporary = values[one];
        values[one] = values[two];
        values[two] = temporary;
    }
}

public class SelectionSortDemo {
    public static void main(String[] args) {
        int maxSize = 100;
        ArraySel arr = new ArraySel(maxSize);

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
        arr.selectionSort();
        arr.display();
    }
}