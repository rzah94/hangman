package org.example.repository;

import java.io.*;
import java.util.Random;

public class Dictionary {

    private final Random random = new Random();

    private static final File file = new File("src/main/java/org/example/dict.txt");
    private static final File tempFile = new File("src/main/java/org/example/dictTemp.txt");

    // Очищает файл, убирает слова с дефисом и маленькие слова
    public static void cleanDictionary() {

        try (BufferedReader reader = new BufferedReader(new FileReader(file));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim().toLowerCase();

                if (!(line.contains("-") || line.length() < 4)) {
                    writer.write(line);
                    writer.newLine();
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (! file.delete()) {
            throw new RuntimeException("Не удалось удалить исходный файл");
        }

        if (! tempFile.renameTo(file)) {
            throw new RuntimeException("Не удалось переименовать временный файл");
        }
    }

    public String getRandomWord() {

        int linesCount = getLinesCount();

        if (linesCount == 0) {
            throw new RuntimeException("Файл словаря пуст");
        }

        int currentCount = 0;
        int randomNumber = random.nextInt(linesCount);

        String word = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (! line.isBlank()) {
                    if (currentCount == randomNumber) {
                        word = line;
                        break;
                    }
                    currentCount++;
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return word;
    }

    private static int getLinesCount() {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (! line.isBlank()) {
                    count++;
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return count;
    }
}
