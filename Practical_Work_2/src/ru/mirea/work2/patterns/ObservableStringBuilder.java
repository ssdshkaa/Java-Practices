package ru.mirea.work2.patterns;

import java.util.ArrayList;

public class ObservableStringBuilder {
    private StringBuilder text = new StringBuilder();
    private ArrayList<StringListener> listeners = new ArrayList<StringListener>();

    public void subscribe(StringListener listener) {
        listeners.add(listener);
    }

    public void unsubscribe(StringListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners() {
        for (StringListener listener : listeners) {
            listener.textChanged(text.toString());
        }
    }

    public ObservableStringBuilder append(String value) {
        text.append(value);
        notifyListeners();
        return this;
    }

    public ObservableStringBuilder insert(int index, String value) {
        text.insert(index, value);
        notifyListeners();
        return this;
    }

    public ObservableStringBuilder delete(int start, int end) {
        text.delete(start, end);
        notifyListeners();
        return this;
    }

    public ObservableStringBuilder replace(int start, int end, String value) {
        text.replace(start, end, value);
        notifyListeners();
        return this;
    }

    public ObservableStringBuilder reverse() {
        text.reverse();
        notifyListeners();
        return this;
    }

    @Override
    public String toString() {
        return text.toString();
    }

    public static void main(String[] args) {
        ObservableStringBuilder builder = new ObservableStringBuilder();
        PrintStringListener listener = new PrintStringListener();

        builder.subscribe(listener);
        builder.append("Привет");
        builder.insert(0, "!");
        builder.delete(0, 1);
        builder.replace(0, 1, "п");
        builder.reverse();
        builder.unsubscribe(listener);
        builder.append("!");
    }
}
