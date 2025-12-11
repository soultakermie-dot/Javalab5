/**
 * View - клас для відображення даних користувачу
 */
public class BookView {
    
    public void displayMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Отримати список книг зазначеного автора");
        System.out.println("2. Отримати список книг, які видані зазначеним видавництвом");
        System.out.println("3. Отримати список книг, виданих пізніше вказаного року");
        System.out.println("4. Відсортувати книги за видавництвами");
        System.out.println("5. Показати всі книги");
        System.out.println("6. Зберегти книги у файл");
        System.out.println("7. Завантажити книги з файлу");
        System.out.println("8. Знайти рядок з максимальною кількістю слів у файлі");
        System.out.println("9. Зашифрувати файл");
        System.out.println("10. Розшифрувати файл");
        System.out.println("11. Підрахувати частоту HTML тегів на веб-сторінці");
        System.out.println("0. Вийти");
        System.out.print("Оберіть опцію: ");
    }

    public void displayBooks(Book[] books) {
        if (books == null || books.length == 0) {
            System.out.println("Книги не знайдено.");
            return;
        }
        
        System.out.println("\n--- Список книг ---");
        for (int i = 0; i < books.length; i++) {
            if (books[i] != null) {
                System.out.println((i + 1) + ". " + books[i]);
            }
        }
        System.out.println();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayError(String error) {
        System.out.println("Помилка: " + error);
    }
}

