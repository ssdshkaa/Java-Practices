package ru.mirea.work2.strings;

public class ProcessStrings implements StringProcessor {
    public int count(String text) {
        return text.length();
    }

    public String oddPositions(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i += 2) {
            result += text.charAt(i);
        }
        return result;
    }

    public String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    public static void main(String[] args) {
        ProcessStrings strings = new ProcessStrings();
        System.out.println(strings.count("hello"));
        System.out.println(strings.oddPositions("hello"));
        System.out.println(strings.reverse("hello"));
    }
}
