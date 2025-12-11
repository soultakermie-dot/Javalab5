import java.io.*;
import java.util.Scanner;

/**
 * Клас для пошуку рядка з максимальною кількістю слів у файлі
 */
public class MaxWordsFinder {
    
    /**
     * Знаходить рядок з максимальною кількістю слів у файлі
     * @param filePath шлях до файлу
     * @return рядок з максимальною кількістю слів або null якщо сталася помилка
     */
    public String findMaxWordsLine(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            String maxLine = null;
            int maxWords = 0;
            
            while ((line = reader.readLine()) != null) {
                int wordCount = countWords(line);
                if (wordCount > maxWords) {
                    maxWords = wordCount;
                    maxLine = line;
                }
            }
            
            return maxLine;
        } catch (FileNotFoundException e) {
            System.err.println("Файл не знайдено: " + filePath);
            return null;
        } catch (IOException e) {
            System.err.println("Помилка при читанні файлу: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Підраховує кількість слів у рядку
     * @param line рядок для аналізу
     * @return кількість слів
     */
    private int countWords(String line) {
        if (line == null || line.trim().isEmpty()) {
            return 0;
        }
        
        String[] words = line.trim().split("\\s+");
        return words.length;
    }
    
    /**
     * Створює тестовий файл для демонстрації
     * @param filePath шлях до файлу
     * @param content вміст файлу
     */
    public void createTestFile(String filePath, String content) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.print(content);
        } catch (IOException e) {
            System.err.println("Помилка при створенні файлу: " + e.getMessage());
        }
    }
}

