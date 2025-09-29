package com.johnscodinglab;

import java.io.*;
import java.util.Scanner;

public class TutorialOne {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the file name: ");
        File file = createFile("src/foo.txt");
        System.out.println("Enter the file contents");
        writeFile(file, scanner.nextLine());

        try {
            Scanner sc = new Scanner(file);
            while (sc.hasNext()) {
                System.out.println(sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private static File createFile(String path) {
        try {
            File file = new File(path);
            if (!file.exists()) {
                file.createNewFile();
            } else {
                System.out.println("File already exists");
            }
            return file;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw new IllegalStateException(e);
        }
    }

    private static void writeFile(File file, String content) {
        try (
                FileWriter fileWriter = new FileWriter(file, true);
                PrintWriter printWriter = new PrintWriter(fileWriter);
        ) {
            printWriter.println(content);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
