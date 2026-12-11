package ru.mirea.work2.patterns;

import java.util.ArrayList;

public class UndoStringBuilder {
    private StringBuilder text = new StringBuilder();
    private ArrayList<Command> history = new ArrayList<Command>();

    private interface Command {
        void undo();
    }

    private class RestoreText implements Command {
        private String oldText;

        public RestoreText(String oldText) {
            this.oldText = oldText;
        }

        public void undo() {
            text.setLength(0);
            text.append(oldText);
        }
    }

    private void save() {
        history.add(new RestoreText(text.toString()));
    }

    public UndoStringBuilder append(String value) {
        save();
        text.append(value);
        return this;
    }

    public UndoStringBuilder insert(int index, String value) {
        save();
        text.insert(index, value);
        return this;
    }

    public UndoStringBuilder delete(int start, int end) {
        save();
        text.delete(start, end);
        return this;
    }

    public UndoStringBuilder replace(int start, int end, String value) {
        save();
        text.replace(start, end, value);
        return this;
    }

    public UndoStringBuilder reverse() {
        save();
        text.reverse();
        return this;
    }

    public void undo() {
        if (history.size() > 0) {
            Command last = history.remove(history.size() - 1);
            last.undo();
        }
    }

    @Override
    public String toString() {
        return text.toString();
    }

    public static void main(String[] args) {
        UndoStringBuilder builder = new UndoStringBuilder();
        builder.append("Hello");
        builder.append(" world");
        System.out.println(builder);
        builder.undo();
        System.out.println(builder);
        builder.reverse();
        System.out.println(builder);
    }
}
