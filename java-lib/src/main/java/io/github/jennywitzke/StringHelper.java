package io.github.jennywitzke;

public class StringHelper {
    public static String shout(String input) {
        return input == null ? "" : input.toUpperCase() + "!";
    }
}
