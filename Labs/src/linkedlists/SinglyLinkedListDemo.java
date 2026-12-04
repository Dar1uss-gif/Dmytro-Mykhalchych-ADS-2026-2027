package linkedlists;

class Link {
    public int id;
    public double value;
    public Link nextLink;

    public Link(int identifier, double amount) {
        id = identifier;
        value = amount;
    }

    public void displayLink() {
        System.out.print("{" + id + ", " + value + "} ");
    }
}

class LinkList {
    private Link first;

    public LinkList() {
        first = null;
    }

    public boolean isEmpty() {
        return (first == null);
    }

    public void insertFirst(int id, double dd) {
        Link newLink = new Link(id, dd);
        newLink.nextLink = first;
        first = newLink;
    }

    public Link deleteFirst() {
        Link temp = first;
        first = first.nextLink;
        return temp;
    }

    public void displayList() {
        System.out.print("List (first-->last): ");
        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.nextLink;
        }
        System.out.println("");
    }
}

public class SinglyLinkedListDemo {
    public static void main(String[] args) {
        LinkList theList = new LinkList();

        theList.insertFirst(22, 2.99);
        theList.insertFirst(44, 4.99);
        theList.insertFirst(66, 6.99);
        theList.insertFirst(88, 8.99);

        theList.displayList();

        while (!theList.isEmpty()) {
            Link aLink = theList.deleteFirst();
            System.out.print("Deleted ");
            aLink.displayLink();
            System.out.println("");
        }
        theList.displayList();
    }
}