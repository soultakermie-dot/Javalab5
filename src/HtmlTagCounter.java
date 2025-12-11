import java.io.*;
import java.net.URL;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Клас для підрахунку частоти HTML тегів на веб-сторінці
 */
public class HtmlTagCounter {
    
    /**
     * Підраховує частоту тегів на сторінці за URL
     * @param urlString URL сторінки
     * @return Map з тегами та їх частотою
     */
    public Map<String, Integer> countTags(String urlString) {
        Map<String, Integer> tagCount = new HashMap<>();
        
        try {
            URL url = new URL(urlString);
            
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream(), "UTF-8"))) {
                
                StringBuilder html = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    html.append(line).append("\n");
                }
                
                // Паттерн для знаходження HTML тегів
                Pattern pattern = Pattern.compile("<([a-zA-Z][a-zA-Z0-9]*)\\b[^>]*>", Pattern.CASE_INSENSITIVE);
                Matcher matcher = pattern.matcher(html.toString());
                
                while (matcher.find()) {
                    String tag = matcher.group(1).toLowerCase();
                    tagCount.put(tag, tagCount.getOrDefault(tag, 0) + 1);
                }
                
            }
        } catch (IOException e) {
            System.err.println("Помилка при завантаженні сторінки: " + e.getMessage());
            return null;
        }
        
        return tagCount;
    }
    
    /**
     * Виводить результати в порядку зростання для тегів в лексикографічному порядку
     * @param tagCount Map з тегами та їх частотою
     */
    public void printSortedByTag(Map<String, Integer> tagCount) {
        if (tagCount == null || tagCount.isEmpty()) {
            System.out.println("Теги не знайдено.");
            return;
        }
        
        System.out.println("\n=== Теги в лексикографічному порядку ===");
        tagCount.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }
    
    /**
     * Виводить результати в порядку зростання по частоті появи тегів
     * @param tagCount Map з тегами та їх частотою
     */
    public void printSortedByFrequency(Map<String, Integer> tagCount) {
        if (tagCount == null || tagCount.isEmpty()) {
            System.out.println("Теги не знайдено.");
            return;
        }
        
        System.out.println("\n=== Теги в порядку зростання частоти ===");
        tagCount.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }
}

