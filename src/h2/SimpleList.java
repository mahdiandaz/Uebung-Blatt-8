package h2;

public class SimpleList {

    Node head;

    public SimpleList() {
        head = new Node(Integer.MIN_VALUE);
    }

    public Node getFirst() {
        return head.next;
    }

    public Node getLast() {
        Node p = head.next;
        if (p == null) return null;
        while (p.next != null) p = p.next;
        return p;
    }

    public void append(int newValue) {
        Node n = new Node(newValue);
        Node last = getLast();
        if (last == null) {
            head.next = n;
        } else {
            last.next = n;
        }
    }

    public Node findFirst(int value) {
        Node p = head.next;
        while (p != null) {
            if (p.value == value) return p;
            p = p.next;
        }
        return null;
    }

    public boolean insertAfter(int preValue, int newValue) {
        Node p = findFirst(preValue);
        if (p == null) return false;
        Node n = new Node(newValue);
        n.next = p.next;
        p.next = n;
        return true;
    }

    public boolean delete(int value) {
        Node prev = head;
        Node cur = head.next;

        while (cur != null) {
            if (cur.value == value) {
                prev.next = cur.next;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    public String toString() {
        Node p = head.next;
        String s = "";
        while (p != null) {
            s += p.value;
            if (p.next != null) s += ", ";
            p = p.next;
        }
        return s;
    }
}
