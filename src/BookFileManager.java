import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Клас для роботи з файлами - збереження та завантаження книг
 */
public class BookFileManager {
    
    /**
     * Зберігає масив книг у файл
     * @param books масив книг для збереження
     * @param filePath шлях до файлу
     * @return true якщо збереження успішне, false інакше
     */
    public boolean saveBooksToFile(Book[] books, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filePath))) {
            
            // Зберігаємо кількість книг
            oos.writeInt(books.length);
            
            // Зберігаємо кожну книгу
            for (Book book : books) {
                oos.writeObject(book);
            }
            
            return true;
        } catch (IOException e) {
            System.err.println("Помилка при збереженні файлу: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Завантажує масив книг з файлу
     * @param filePath шлях до файлу
     * @return масив книг або null якщо сталася помилка
     */
    public Book[] loadBooksFromFile(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filePath))) {
            
            // Читаємо кількість книг
            int count = ois.readInt();
            List<Book> booksList = new ArrayList<>();
            
            // Читаємо кожну книгу
            for (int i = 0; i < count; i++) {
                Book book = (Book) ois.readObject();
                booksList.add(book);
            }
            
            return booksList.toArray(new Book[0]);
        } catch (FileNotFoundException e) {
            System.err.println("Файл не знайдено: " + filePath);
            return null;
        } catch (IOException e) {
            System.err.println("Помилка при читанні файлу: " + e.getMessage());
            return null;
        } catch (ClassNotFoundException e) {
            System.err.println("Помилка при десеріалізації: " + e.getMessage());
            return null;
        }
    }
}

