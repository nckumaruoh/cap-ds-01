package capds01.ds.algo;

public class Sort {
    public static <T> void mergeSort(T[] a, java.util.Comparator<T> cmp) {
        if (a.length <= 1) return;
        @SuppressWarnings("unchecked")
        T[] tmp = (T[]) new Object[a.length];
        ms(a, tmp, 0, a.length - 1, cmp);
    }

    private static <T> void ms(T[] a, T[] tmp, int l, int r, java.util.Comparator<T> cmp) {
        if (l >= r) return;
        int m = (l + r) >>> 1;
        ms(a, tmp, l, m, cmp);
        ms(a, tmp, m + 1, r, cmp);
        merge(a, tmp, l, m, r, cmp);
    }
    public static <T> void insertion(T[] a, java.util.Comparator<T> cmp) {
    for (int i = 1; i < a.length; i++) {
        T key = a[i];
        int j = i - 1;
        while (j >= 0 && cmp.compare(a[j], key) > 0) {
            a[j + 1] = a[j];
            j--;
        }
        a[j + 1] = key;
    }
}

    private static <T> void merge(T[] a, T[] tmp, int l, int m, int r, java.util.Comparator<T> cmp) {
        int i = l, j = m + 1, k = l;
        while (i <= m && j <= r) {
            if (cmp.compare(a[i], a[j]) <= 0) tmp[k++] = a[i++];
            else tmp[k++] = a[j++];
        }
        while (i <= m) tmp[k++] = a[i++];
        while (j <= r) tmp[k++] = a[j++];
        for (int x = l; x <= r; x++) a[x] = tmp[x];
    }
}