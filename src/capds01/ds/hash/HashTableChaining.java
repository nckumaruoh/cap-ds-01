package capds01.ds.hash;

import capds01.ds.list.SinglyLinkedList;

public class HashTableChaining<K, V> {

    private static class Entry<K, V> {
        K k;
        V v;
        Entry(K k, V v) { this.k = k; this.v = v; }
    }

    private final SinglyLinkedList<Entry<K, V>>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public HashTableChaining(int cap) {
        buckets = (SinglyLinkedList<Entry<K, V>>[]) new SinglyLinkedList[cap];
        for (int i = 0; i < cap; i++) buckets[i] = new SinglyLinkedList<>();
        size = 0;
    }

    private int idx(K key) {
        int h = (key == null) ? 0 : key.hashCode();
        h = h & 0x7fffffff;
        return h % buckets.length;
    }

    public int size() { return size; }

    public void put(K key, V val) {
        int i = idx(key);
        Entry<K, V> e = buckets[i].findFirst(x ->
                (key == null && x.k == null) || (key != null && key.equals(x.k))
        );
        if (e != null) { e.v = val; return; }
        buckets[i].addLast(new Entry<>(key, val));
        size++;
    }

    public V get(K key) {
        int i = idx(key);
        Entry<K, V> e = buckets[i].findFirst(x ->
                (key == null && x.k == null) || (key != null && key.equals(x.k))
        );
        return e == null ? null : e.v;
    }

    public boolean remove(K key) {
        int i = idx(key);
        boolean ok = buckets[i].removeFirstMatch(x ->
                (key == null && x.k == null) || (key != null && key.equals(x.k))
        );
        if (ok) size--;
        return ok;
    }
}