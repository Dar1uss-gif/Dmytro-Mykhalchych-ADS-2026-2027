package arrays;

public class LowArray {
    private final long[] elements;

    public LowArray(int size) {
        elements = new long[size];
    }

    public void setElem(int index, long value) {
        elements[index] = value;
    }

    public long getElem(int index) {
        return elements[index];
    }
}