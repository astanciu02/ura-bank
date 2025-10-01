package com.example.urabank.model.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileUtil {

    public static String readFromFile(String filePath)
    {
        try {
            return new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (IOException e) {
            System.err.println ("Error reading file: " + e.getMessage());
            return "[]"; //returneaza un array JSON gol daca fisierul nu exista
        }
    }

    public static void writeToFile(String filePath, String content)
    {
        try {
            Files.createDirectories(Paths.get(filePath).getParent());
            Files.write(Paths.get(filePath), content.getBytes());
        } catch (IOException e) {
            System.err.println ("Error writing file: " + e.getMessage());
        }
    }
}
