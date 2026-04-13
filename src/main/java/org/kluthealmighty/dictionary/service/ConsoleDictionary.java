package org.kluthealmighty.dictionary.service;

import org.kluthealmighty.dictionary.model.OperationResult;
import org.springframework.stereotype.Component;

import java.util.*;


import static org.kluthealmighty.dictionary.util.ConsoleUI.*;

@Component
public class ConsoleDictionary {

    private final DictionaryManager dictionaryManager;
    private final Scanner scanner;

    public ConsoleDictionary(DictionaryManager dictionaryManager) {
        this.dictionaryManager = dictionaryManager;
        this.scanner = new Scanner(System.in);
    }


    public void start() {
        boolean continueLoop;
        do {
            showMenu();
            System.out.print("Choose: ");
            String action = scanner.nextLine().trim();

            continueLoop = handleAction(action);
            if (continueLoop) waitForEnter();
        }
        while (continueLoop);
    }

    private void showMenu() {
        System.out.println("\n=== CURRENT DICTIONARY: " + dictionaryManager.getActiveDictionary().getName() + " ===");
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Add word");
        System.out.println("2. Lookup word");
        System.out.println("3. Show all entries");
        System.out.println("4. Delete word");
        System.out.println("5. Switch dictionary");
        System.out.println("0. Exit");
    }

    private boolean handleAction(String action) {
        switch (action) {
            case "1": put(); break;
            case "2": get(); break;
            case "3": entrySet(); break;
            case "4": delete(); break;
            case "5": switchDictionary(); break;
            case "0": exit(); return false;
            default: defaultResponse(); break;
        }
        return true;
    }

    private void waitForEnter() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }


    private void put() {
        System.out.print("Enter key: ");
        String key = scanner.nextLine().trim();
        System.out.print("Enter value: ");
        String value = scanner.nextLine().trim();

        // Show progress with \r
        showProgress("Adding word");

        OperationResult<Void> result = dictionaryManager.getActiveDictionary().put(key, value);
        clearCurrentLine();
        if (result.isSuccess()) {
            System.out.println("Successfully added: " + key + " -> " + value);
        } else {
            System.out.println("[ERROR]: " + result.getErrorMessage());
        }
    }

    private void get() {
        System.out.print("Enter key to lookup: ");
        String key = scanner.nextLine().trim();

        // Show searching animation
        showSearching();

        OperationResult<String> result = dictionaryManager.getActiveDictionary().get(key);
        clearCurrentLine();

        if (result.isSuccess()) {
            System.out.println("Value: " + result.getValue());
        } else {
            System.out.println("[ERROR]: " + result.getErrorMessage());
        }
    }

    private void entrySet() {
        showProgress("Loading dictionary");

        OperationResult<Set<Map.Entry<String, String>>> result = dictionaryManager.getActiveDictionary().entrySet();
        clearCurrentLine();

        if (result.isSuccess()) {
            Set<Map.Entry<String, String>> entries = result.getValue();
            if (entries.isEmpty()) {
                System.out.println("Dictionary is empty.");
            } else {
                System.out.println("Dictionary contents (" + entries.size() + " words):");
                System.out.println("-".repeat(40));
                entries.forEach(e -> System.out.println("\t" + e.getKey() + " -> " + e.getValue()));
                System.out.println("-".repeat(40));
            }
        } else {
            System.out.println("[ERROR]: " + result.getErrorMessage());
        }
    }

    private void delete() {
        System.out.print("Enter key to delete: ");
        String key = scanner.nextLine().trim();

        showProgress("Deleting word");

        OperationResult<Void> result = dictionaryManager.getActiveDictionary().delete(key);
        clearCurrentLine();

        if (result.isSuccess()) {
            System.out.println("Deleted: " + key);
        } else {
            System.out.println("[ERROR]: " + result.getErrorMessage());
        }
    }

    private void switchDictionary() {
        List<String> dictNames = dictionaryManager.getDictionaryNames();
        showProgress("Loading dictionaries");
        clearCurrentLine();
        if (dictNames.size() == 1) {
            System.out.println("Only one dictionary available. Cannot switch.");
            return;
        }

        System.out.println("\n--- Available Dictionaries ---");
        for (int i = 0; i < dictNames.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, dictNames.get(i));
        }

        System.out.print("\nSelect dictionary (1-" + dictNames.size() + "): ");
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice >= 1 && choice <= dictNames.size()) {
                dictionaryManager.setActiveDictionary(dictNames.get(choice-1));
                System.out.println("Switched to: " +
                        dictionaryManager.getActiveDictionary().getName());
            } else {
                System.out.println("Invalid choice. Keeping current dictionary.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Keeping current dictionary.");
        }
    }
    private void exit() {
        showProgress("Exiting");
        clearCurrentLine();
        System.out.println("Goodbye ^_^");
    }

    private void defaultResponse(){
        System.out.println("Invalid action. Try again.");
        sleep(500);
    }
}