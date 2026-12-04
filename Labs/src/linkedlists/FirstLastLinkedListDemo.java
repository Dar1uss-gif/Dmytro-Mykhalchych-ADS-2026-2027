package linkedlists;

class LinkFL {
    public long data;
    public LinkFL nextLink;

    public LinkFL(long value) {
        data = value;
    }

    public void displayLink() {
        System.out.print(data + " ");
    }
}

class FirstLastList {
    private LinkFL first;
    private LinkFL last;

    public FirstLastList() {
        first = null;
        last = null;
    }

    public boolean isEmpty() {
        return first == null;
    }

    public void insertFirst(long dd) {
        LinkFL newLink = new LinkFL(dd);
        if (isEmpty()) {
            last = newLink;
        }
        newLink.nextLink = first;
        first = newLink;
    }

    public void insertLast(long dd) {
        LinkFL newLink = new LinkFL(dd);
        if (isEmpty()) {
            first = newLink;
        } else {
            last.nextLink = newLink;
        }
        last = newLink;
    }

    public long deleteFirst() {
        long removed = first.data;
        if (first.nextLink == null) {
            last = null;
        }
        first = first.nextLink;
        return removed;
    }

    public void displayList() {
        System.out.print("List (first-->last): ");
        LinkFL current = first;
        while (current != null) {
            current.displayLink();
            current = current.nextLink;
        }
        System.out.println("");
    }
}

public class FirstLastLinkedListDemo {
    public static void main(String[] args) {
        FirstLastList theList = new FirstLastList();

        theList.insertFirst(22);
        theList.insertFirst(44);
        theList.insertFirst(66);

        theList.insertLast(11);
        theList.insertLast(33);
        theList.insertLast(55);

        theList.displayList();

        theList.deleteFirst();
        theList.deleteFirst();

        theList.displayList();
    }
}