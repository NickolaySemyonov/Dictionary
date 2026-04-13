package org.kluthealmighty.dictionary.util;

public class ConsoleUI {

    /// Shows a simple progress indicator on the same line
    public static void showProgress(String task) {
        System.out.print(task);
        for (int i = 0; i < 3; i++) {
            System.out.print(".");
            sleep(150);
        }
    }

    /// Shows searching animation
    public static void showSearching() {
        char[] spinner = {'⠋', '⠙', '⠹', '⠸', '⠼', '⠴', '⠦', '⠧', '⠇', '⠏'};
        for (int i = 0; i < 10; i++) {
            System.out.print("\rSearching " + spinner[i % spinner.length]);
            sleep(50);
        }
    }

    /// Clears the current line (move cursor to start and overwrite with spaces)
    public static void clearCurrentLine() {
        System.out.print("\r" + " ".repeat(50) + "\r");
    }

    public static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException _) {
            Thread.currentThread().interrupt();
        }
    }

}
