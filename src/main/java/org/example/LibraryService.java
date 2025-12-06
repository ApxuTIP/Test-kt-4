package org.example;

public class LibraryService {
    private final IBookRepository bookRepository;
    private final IStudentRepository studentRepository;
    private final NotificationService notificationService;

    public LibraryService(IBookRepository bookRepository,
                          IStudentRepository studentRepository,
                          NotificationService notificationService) {
        this.bookRepository = bookRepository;
        this.studentRepository = studentRepository;
        this.notificationService = notificationService;
    }

    public BorrowResult borrowBook(int studentId, int bookId) {
        Student student = studentRepository.getStudentById(studentId);
        if (student == null) {
            notificationService.sendWarningNotification("Студент не найден");
            return new BorrowResult(false, "Студент не найден");
        }

        Book book = bookRepository.getBookById(bookId);
        if (book == null) {
            notificationService.sendWarningNotification("Книга не найдена");
            return new BorrowResult(false, "Книга не найдена");
        }

        if (!book.isAvailable) {
            notificationService.sendWarningNotification("Книга уже занята");
            return new BorrowResult(false, "Книга уже занята");
        }

        book.isAvailable = false;
        bookRepository.updateBook(book);

        notificationService.sendSuccessNotification(student.name, book.title);

        return new BorrowResult(true, student.name + " взял " + book.title);
    }
}