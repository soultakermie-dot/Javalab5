import java.util.Scanner;

/**
 * Головний клас програми
 * Ініціалізує дані та запускає меню
 */
public class Main {
    private static final String[] TITLES = {
        "Java: Повний посібник", "Алгоритми та структури даних", "Чистий код",
        "Design Patterns", "Effective Java", "Head First Java", "Spring в дії",
        "Теорія алгоритмів", "Бази даних", "Веб-розробка", "Мобільна розробка",
        "Штучний інтелект", "Машинне навчання", "Кібербезпека", "DevOps практики"
    };

    private static final String[] AUTHORS = {
        "Герберт Шилдт", "Роберт Лафоре", "Роберт Мартін", "Gang of Four",
        "Джошуа Блох", "Кеті Сьєрра", "Крейг Воллс", "Томас Кормен",
        "Джон Конноллі", "Джон Дакетт", "Джон Резиг", "Стюарт Расселл",
        "Ендрю Нг", "Вільям Столлінгс", "Джин Кім"
    };

    private static final String[] PUBLISHERS = {
        "Видавництво Старого Лева", "Наш Формат", "КМ-Букс", "Фабула",
        "Видавництво Старого Лева", "Наш Формат", "КМ-Букс", "Фабула",
        "Видавництво Старого Лева", "Наш Формат", "КМ-Букс", "Фабула",
        "Видавництво Старого Лева", "Наш Формат", "КМ-Букс"
    };

    private static final int[] YEARS = {2015, 2016, 2017, 2018, 2019, 2020, 2021, 2022, 2023, 2024};
    private static final int[] PAGES = {300, 450, 600, 350, 500, 400, 550, 380, 420, 480};
    private static final double[] PRICES = {250.0, 350.0, 450.0, 300.0, 400.0, 380.0, 420.0, 320.0, 360.0, 440.0};

    public static void main(String[] args) {
        // Створення масиву з 15 книгами
        Book[] books = createBooksArray(15);
        
        // Створення компонентів MVC
        BookView view = new BookView();
        BookController controller = new BookController(books, view);
        
        // Виведення вихідного масиву після створення
        System.out.println("=== ВИХІДНИЙ МАСИВ ПІСЛЯ СТВОРЕННЯ ===");
        view.displayBooks(books);
        
        // Запуск меню
        runMenu(controller, view);
    }

    /**
     * Створює масив книг з попередньо підготовлених даних
     */
    private static Book[] createBooksArray(int size) {
        Book[] books = new Book[size];
        for (int i = 0; i < size; i++) {
            String title = TITLES[i % TITLES.length];
            String author = AUTHORS[i % AUTHORS.length];
            String publisher = PUBLISHERS[i % PUBLISHERS.length];
            int year = YEARS[i % YEARS.length];
            int pages = PAGES[i % PAGES.length];
            double price = PRICES[i % PRICES.length];
            
            books[i] = new Book(title, author, publisher, year, pages, price);
        }
        return books;
    }

    /**
     * Запускає головне меню програми
     */
    private static void runMenu(BookController controller, BookView view) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            view.displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Введіть ім'я автора: ");
                    String author = scanner.nextLine().trim();
                    controller.findBooksByAuthor(author);
                    break;

                case "2":
                    System.out.print("Введіть назву видавництва: ");
                    String publisher = scanner.nextLine().trim();
                    controller.findBooksByPublisher(publisher);
                    break;

                case "3":
                    System.out.print("Введіть рік: ");
                    try {
                        int year = Integer.parseInt(scanner.nextLine().trim());
                        controller.findBooksAfterYear(year);
                    } catch (NumberFormatException e) {
                        view.displayError("Невірний формат року. Введіть число.");
                    }
                    break;

                case "4":
                    controller.sortBooksByPublisher();
                    break;

                case "5":
                    controller.showAllBooks();
                    break;

                case "6":
                    System.out.print("Введіть шлях та ім'я файлу для збереження (наприклад, books.dat): ");
                    try {
                        String savePath = scanner.nextLine().trim();
                        if (savePath.isEmpty()) {
                            view.displayError("Шлях до файлу не може бути порожнім.");
                        } else {
                            controller.saveBooksToFile(savePath);
                        }
                    } catch (Exception e) {
                        view.displayError("Помилка: " + e.getMessage());
                    }
                    break;

                case "7":
                    System.out.print("Введіть шлях та ім'я файлу для завантаження (наприклад, books.dat): ");
                    try {
                        String loadPath = scanner.nextLine().trim();
                        if (loadPath.isEmpty()) {
                            view.displayError("Шлях до файлу не може бути порожнім.");
                        } else {
                            controller.loadBooksFromFile(loadPath);
                        }
                    } catch (Exception e) {
                        view.displayError("Помилка: " + e.getMessage());
                    }
                    break;

                case "8":
                    System.out.print("Введіть шлях до файлу для пошуку рядка з максимальною кількістю слів: ");
                    try {
                        String filePath = scanner.nextLine().trim();
                        if (filePath.isEmpty()) {
                            view.displayError("Шлях до файлу не може бути порожнім.");
                        } else {
                            MaxWordsFinder finder = new MaxWordsFinder();
                            String maxLine = finder.findMaxWordsLine(filePath);
                            if (maxLine != null) {
                                int wordCount = maxLine.trim().split("\\s+").length;
                                view.displayMessage("Рядок з максимальною кількістю слів (" + wordCount + " слів):");
                                view.displayMessage(maxLine);
                            } else {
                                view.displayError("Не вдалося знайти рядок або файл порожній.");
                            }
                        }
                    } catch (Exception e) {
                        view.displayError("Помилка: " + e.getMessage());
                    }
                    break;

                case "9":
                    System.out.print("Введіть шлях до файлу для шифрування: ");
                    try {
                        String inputPath = scanner.nextLine().trim();
                        System.out.print("Введіть шлях для збереження зашифрованого файлу: ");
                        String outputPath = scanner.nextLine().trim();
                        System.out.print("Введіть ключовий символ для шифрування: ");
                        String keyInput = scanner.nextLine().trim();
                        if (keyInput.isEmpty() || inputPath.isEmpty() || outputPath.isEmpty()) {
                            view.displayError("Всі поля повинні бути заповнені.");
                        } else {
                            char keyChar = keyInput.charAt(0);
                            EncryptionFilter encryptor = new EncryptionFilter(keyChar);
                            if (encryptor.encryptFile(inputPath, outputPath)) {
                                view.displayMessage("Файл успішно зашифровано: " + outputPath);
                            } else {
                                view.displayError("Не вдалося зашифрувати файл.");
                            }
                        }
                    } catch (Exception e) {
                        view.displayError("Помилка: " + e.getMessage());
                    }
                    break;

                case "10":
                    System.out.print("Введіть шлях до зашифрованого файлу: ");
                    try {
                        String inputPath = scanner.nextLine().trim();
                        System.out.print("Введіть шлях для збереження розшифрованого файлу: ");
                        String outputPath = scanner.nextLine().trim();
                        System.out.print("Введіть ключовий символ для дешифрування: ");
                        String keyInput = scanner.nextLine().trim();
                        if (keyInput.isEmpty() || inputPath.isEmpty() || outputPath.isEmpty()) {
                            view.displayError("Всі поля повинні бути заповнені.");
                        } else {
                            char keyChar = keyInput.charAt(0);
                            EncryptionFilter decryptor = new EncryptionFilter(keyChar);
                            if (decryptor.decryptFile(inputPath, outputPath)) {
                                view.displayMessage("Файл успішно розшифровано: " + outputPath);
                            } else {
                                view.displayError("Не вдалося розшифрувати файл.");
                            }
                        }
                    } catch (Exception e) {
                        view.displayError("Помилка: " + e.getMessage());
                    }
                    break;

                case "11":
                    System.out.print("Введіть URL веб-сторінки для аналізу тегів: ");
                    try {
                        String url = scanner.nextLine().trim();
                        if (url.isEmpty()) {
                            view.displayError("URL не може бути порожнім.");
                        } else {
                            HtmlTagCounter counter = new HtmlTagCounter();
                            var tagCount = counter.countTags(url);
                            if (tagCount != null && !tagCount.isEmpty()) {
                                counter.printSortedByTag(tagCount);
                                counter.printSortedByFrequency(tagCount);
                            } else {
                                view.displayError("Не вдалося завантажити сторінку або теги не знайдено.");
                            }
                        }
                    } catch (Exception e) {
                        view.displayError("Помилка: " + e.getMessage());
                    }
                    break;

                case "0":
                    running = false;
                    System.out.println("До побачення!");
                    break;

                default:
                    view.displayError("Невірний вибір. Спробуйте ще раз.");
            }
        }

        scanner.close();
    }
}

