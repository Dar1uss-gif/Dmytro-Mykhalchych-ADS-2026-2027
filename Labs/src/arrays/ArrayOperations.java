package arrays;

public class ArrayOperations {
    public static void main(String[] args) {
        long[] values = new long[100];
        int elementCount = 10;
        int position;

        values[0] = 77;
        values[1] = 99;
        values[2] = 44;
        values[3] = 55;
        values[4] = 22;
        values[5] = 88;
        values[6] = 11;
        values[7] = 00;
        values[8] = 66;
        values[9] = 33;

        printValues(values, elementCount);

        long searchKey = 66;
        position = findIndex(values, elementCount, searchKey);
        if (position == elementCount) {
            System.out.println("Can not find " + searchKey);
        } else {
            System.out.println("Found " + searchKey);
        }

        searchKey = 55;
        position = findIndex(values, elementCount, searchKey);
        for (int index = position; index < elementCount - 1; index++) {
            values[index] = values[index + 1];
        }
        elementCount--;

        printValues(values, elementCount);
    }

    private static int findIndex(long[] values, int elementCount, long key) {
        int index = 0;
        while (index < elementCount && values[index] != key) {
            index++;
        }
        return index;
    }

    private static void printValues(long[] values, int elementCount) {
        for (int index = 0; index < elementCount; index++) {
            System.out.print(values[index] + " ");
        }
        System.out.println("");
    }
}