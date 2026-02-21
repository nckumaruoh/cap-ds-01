package capds01.ds.list;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class SinglyLinkedList<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T d) { data = d; }
    }

    private Node<T> head;
    private int size;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void addLast(T x) {
        Node<T> n = new Node<>(x);
        if (head == null) head = n;
        else {
            Node<T> cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = n;
        }
        size++;
    }

    public T findFirst(Predicate<T> pred) {
        Node<T> cur = head;
        while (cur != null) {
            if (pred.test(cur.data)) return cur.data;
            cur = cur.next;
        }
        return null;
    }

    public boolean removeFirstMatch(Predicate<T> pred) {
        if (head == null) return false;
        if (pred.test(head.data)) {
            head = head.next;
            size--;
            return true;
        }
        Node<T> prev = head;
        Node<T> cur = head.next;
        while (cur != null) {
            if (pred.test(cur.data)) {
                prev.next = cur.next;
                size--;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    public void forEach(Consumer<T> fn) {
        Node<T> cur = head;
        while (cur != null) {
            fn.accept(cur.data);
            cur = cur.next;
        }
    }

    public Object[] toArray() {
        Object[] arr = new Object[size];
        Node<T> cur = head;
        int i = 0;
        while (cur != null) {
            arr[i++] = cur.data;
            cur = cur.next;
        }
        return arr;
    }
}