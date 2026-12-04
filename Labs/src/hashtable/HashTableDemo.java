package hashtable;

class DataItem {
    private final int key;

    public DataItem(int value) {
        key = value;
    }

    public int getKey() {
        return key;
    }
}

class HashTable {
    private final DataItem[] cells;
    private final int size;
    private final DataItem deletedMarker;

    public HashTable(int capacity) {
        size = capacity;
        cells = new DataItem[size];
        deletedMarker = new DataItem(-1);
    }

    public void displayTable() {
        System.out.print("Table: ");
        for (int index = 0; index < size; index++) {
            if (cells[index] != null) {
                System.out.print(cells[index].getKey() + " ");
            } else {
                System.out.print("** ");
            }
        }
        System.out.println("");
    }

    public int hashFunc(int key) {
        return key % size;
    }

    public void insert(DataItem item) {
        int key = item.getKey();
        int position = hashFunc(key);

        while (cells[position] != null && cells[position].getKey() != -1) {
            position++;
            position %= size;
        }
        cells[position] = item;
    }

    public DataItem delete(int key) {
        int position = hashFunc(key);

        while (cells[position] != null) {
            if (cells[position].getKey() == key) {
                DataItem removed = cells[position];
                cells[position] = deletedMarker;
                return removed;
            }
            position++;
            position %= size;
        }
        return null;
    }

    public DataItem find(int key) {
        int position = hashFunc(key);

        while (cells[position] != null) {
            if (cells[position].getKey() == key) {
                return cells[position];
            }
            position++;
            position %= size;
        }
        return null;
    }
}

public class HashTableDemo {
    public static void main(String[] args) {
        DataItem aDataItem;
        int aKey, size, n;

        size = 15;
        n = 7;

        HashTable theHashTable = new HashTable(size);

        for (int j = 0; j < n; j++) {
            aKey = (int) (java.lang.Math.random() * 99);
            aDataItem = new DataItem(aKey);
            theHashTable.insert(aDataItem);
        }

        theHashTable.displayTable();

        aKey = 45;
        aDataItem = theHashTable.find(aKey);
        if (aDataItem != null)
            System.out.println("Found " + aKey);
        else
            System.out.println("Could not find " + aKey);
    }
}