package capds01.service;

import capds01.ds.stack.ArrayStack;

public class UndoService {
    public interface UndoAction { void undo(); }

    private final ArrayStack<UndoAction> st = new ArrayStack<>();

    public void record(UndoAction a) { st.push(a); }

    public boolean undoLast() {
        UndoAction a = st.pop();
        if (a == null) return false;
        a.undo();
        return true;
    }
}