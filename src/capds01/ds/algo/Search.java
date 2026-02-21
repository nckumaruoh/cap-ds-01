package capds01.ds.algo;

public class Search {
    // Linear search for unsorted arrays
    public static <T> int linear(T[] arr, java.util.function.Predicate<T> pred) {
        for (int i = 0; i < arr.length; i++) {
            if (pred.test(arr[i])) return i;
        }
        return -1;
    }

    // Binary search on sorted array using comparator
    public static <T> int binary(T[] arr, T key, java.util.Comparator<T> cmp) {
        int l = 0, r = arr.length - 1;
        while (l <= r) {
            int m = (l + r) >>> 1;
            int c = cmp.compare(arr[m], key);
            if (c == 0) return m;
            if (c < 0) l = m + 1;
            else r = m - 1;
        }
        return -1;
    }
}