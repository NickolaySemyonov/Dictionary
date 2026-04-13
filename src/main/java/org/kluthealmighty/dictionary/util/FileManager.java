package org.kluthealmighty.dictionary.util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FileManager {

    public static Map<String, String> readMap(String fileName) throws IOException {
        Map<String, String> map = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    map.put(parts[0].trim(), parts[1].trim());
                }
            }
        }
        return map;
    }

    public static void saveEntrySet(Set<Map.Entry<String, String>> entrySet, String fileName) throws IOException {
        ensureParentDirExists(fileName);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, String> entry : entrySet) {
                bw.write(entry.getKey() + ":" + entry.getValue());
                bw.newLine();
            }
        }
    }

    private static void ensureParentDirExists(String fileName) throws IOException {
        Path path = Paths.get(fileName);
        Path parentDir = path.getParent();
        if (parentDir != null) {
            //creates missing directories
            Files.createDirectories(parentDir);
        }
    }

}
