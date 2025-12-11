import java.util.Comparator;

/**
 * Comparator для сортування книг за видавництвами
 */
public class BookPublisherComparator implements Comparator<Book> {
    @Override
    public int compare(Book book1, Book book2) {
        return book1.getPublisher().compareToIgnoreCase(book2.getPublisher());
    }
}

