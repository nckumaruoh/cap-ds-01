package capds01.ds.stack;

public class ArrayStack<T> {
    private Object[] a;
    private int top;

    public ArrayStack() {
        a = new Object[16];
        top = 0;
    }

    public boolean isEmpty() { return top == 0; }
    public int size() { return top; }

    public void push(T x) {
        if (top == a.length) grow();
        a[top++] = x;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (top == 0) return null;
        T v = (T) a[--top];
        a[top] = null;
        return v;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (top == 0) return null;
        return (T) a[top - 1];
    }

    private void grow() {
        Object[] b = new Object[a.length * 2];
        System.arraycopy(a, 0, b, 0, a.length);
        a = b;
    }
}