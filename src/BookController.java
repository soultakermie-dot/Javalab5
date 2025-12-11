import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Controller - клас для обробки логіки роботи з масивом книг
 */
public class BookController {
    private Book[] books;
    private BookView view;

    public BookController(Book[] books, BookView view) {
        this.books = books;
        this.view = view;
    }

    /**
     * Отримати список книг зазначеного автора
     */
    public void findBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book != null && book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }
        
        if (result.isEmpty()) {
            view.displayMessage("Книги автора '" + author + "' не знайдено.");
        } else {
            view.displayMessage("Знайдено " + result.size() + " книг(и) автора '" + author + "':");
            view.displayBooks(result.toArray(new Book[0]));
        }
    }

    /**
     * Отримати список книг, які видані зазначеним видавництвом
     */
    public void findBooksByPublisher(String publisher) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book != null && book.getPublisher().equalsIgnoreCase(publisher)) {
                result.add(book);
            }
        }
        
        if (result.isEmpty()) {
            view.displayMessage("Книги видавництва '" + publisher + "' не знайдено.");
        } else {
            view.displayMessage("Знайдено " + result.size() + " книг(и) видавництва '" + publisher + "':");
            view.displayBooks(result.toArray(new Book[0]));
        }
    }

    /**
     * Отримати список книг, виданих пізніше вказаного року
     */
    public void findBooksAfterYear(int year) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book != null && book.getYear() > year) {
                result.add(book);
            }
        }
        
        if (result.isEmpty()) {
            view.displayMessage("Книги, виданих після " + year + " року, не знайдено.");
        } else {
            view.displayMessage("Знайдено " + result.size() + " книг(и), виданих після " + year + " року:");
            view.displayBooks(result.toArray(new Book[0]));
        }
    }

    /**
     * Відсортувати книги за видавництвами
     */
    public void sortBooksByPublisher() {
        Book[] sortedBooks = Arrays.copyOf(books, books.length);
        Arrays.sort(sortedBooks, new BookPublisherComparator());
        
        view.displayMessage("Книги відсортовані за видавництвами:");
        view.displayBooks(sortedBooks);
    }

    /**
     * Показати всі книги
     */
    public void showAllBooks() {
        view.displayBooks(books);
    }

    public Book[] getBooks() {
        return books;
    }
}

