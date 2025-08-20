import java.util.ArrayList;
import java.util.function.Predicate;

/**
 * Simple singly linked list with head/tail pointers.
 * All operations are implemented from scratch (no java.util.LinkedList).
 */
public class SinglyLinkedList<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T d) { data = d; }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    /** O(1) */
    public void addFirst(T data) {
        Node<T> n = new Node<>(data);
        n.next = head;
        head = n;
        if (tail == null) tail = n;
        size++;
    }

    /** O(1) */
    public void addLast(T data) {
        Node<T> n = new Node<>(data);
        if (tail == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    /** O(n) to reach index */
    public void insertAt(int index, T data) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        if (index == 0) { addFirst(data); return; }
        if (index == size) { addLast(data); return; }
        Node<T> prev = head;
        for (int i = 0; i < index - 1; i++) prev = prev.next;
        Node<T> n = new Node<>(data);
        n.next = prev.next;
        prev.next = n;
        size++;
    }

    /** O(1) */
    public T removeFirst() {
        if (head == null) throw new IllegalStateException("List is empty");
        T val = head.data;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return val;
    }

    /** O(n) */
    public T removeLast() {
        if (head == null) throw new IllegalStateException("List is empty");
        if (head.next == null) return removeFirst();
        Node<T> prev = head;
        while (prev.next != null && prev.next.next != null) prev = prev.next;
        T val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    /** O(n) */
    public T removeAt(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index == 0) return removeFirst();
        Node<T> prev = head;
        for (int i = 0; i < index - 1; i++) prev = prev.next;
        T val = prev.next.data;
        if (prev.next == tail) tail = prev;
        prev.next = prev.next.next;
        size--;
        return val;
    }

    /** O(n) — remove first element that matches the predicate */
    public boolean removeFirstMatch(Predicate<T> pred) {
        Node<T> prev = null, curr = head;
        while (curr != null) {
            if (pred.test(curr.data)) {
                if (prev == null) { head = curr.next; if (head == null) tail = null; }
                else { prev.next = curr.next; if (curr == tail) tail = prev; }
                size--;
                return true;
            }
            prev = curr; curr = curr.next;
        }
        return false;
    }

    /** O(n) — find and return the first element that matches or null */
    public T findFirst(Predicate<T> pred) {
        for (Node<T> n = head; n != null; n = n.next) {
            if (pred.test(n.data)) return n.data;
        }
        return null;
    }

    /** O(n) */
    public int indexOf(T data) {
        int idx = 0;
        for (Node<T> n = head; n != null; n = n.next) {
            if ((data == null && n.data == null) || (data != null && data.equals(n.data))) return idx;
            idx++;
        }
        return -1;
    }

    /** O(n) */
    public boolean contains(T data) { return indexOf(data) != -1; }

    /** O(n) */
    public void reverse() {
        Node<T> prev = null, curr = head;
        tail = head;
        while (curr != null) {
            Node<T> next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public ArrayList<T> toArrayList() {
        ArrayList<T> out = new ArrayList<>(size);
        for (Node<T> n = head; n != null; n = n.next) out.add(n.data);
        return out;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Node<T> n = head; n != null; n = n.next) sb.append(n.data).append(" -> ");
        sb.append("null");
        return sb.toString();
    }
}
