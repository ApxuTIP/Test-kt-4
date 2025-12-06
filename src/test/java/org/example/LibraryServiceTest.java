package org.example;

import org.easymock.EasyMock;
import org.hamcrest.core.Is;
import org.junit.Test;

import static org.easymock.EasyMock.anyObject;
import static org.easymock.EasyMock.expectLastCall;
import static org.junit.Assert.*;

public class LibraryServiceTest {

    private IBookRepository bookMock;
    private IStudentRepository studentMock;
    private NotificationService notificationMock;
    private LibraryService libraryService;

    private Book availableBook;
    private Book unavailableBook;
    private Student student1;
    private Student student2;

    public LibraryServiceTest(){
        bookMock = EasyMock.createMock(IBookRepository.class);
        studentMock = EasyMock.mock(IStudentRepository.class);
        notificationMock = EasyMock.mock(NotificationService.class);

        Book book1 = new Book(1, "asd", "qwe", true);
        Book book3 = new Book(3, "asd", "qwe", false);

        Student student1 = new Student(1, "zxc", 12);
        Student student2 = new Student(2, "zxc", 12);

        EasyMock.expect(bookMock.getBookById(1)).andStubReturn(book1);
        EasyMock.expect(bookMock.getBookById(4)).andStubReturn(null);
        EasyMock.expect(bookMock.getBookById(3)).andStubReturn(book3);
        bookMock.updateBook(anyObject(Book.class));
        expectLastCall();

        notificationMock.sendWarningNotification(anyObject(String.class));
        expectLastCall();
        notificationMock.sendSuccessNotification(anyObject(String.class),anyObject(String.class));
        expectLastCall();
        EasyMock.expect(studentMock.getStudentById(1)).andReturn(student1);
        EasyMock.expect(studentMock.getStudentById(3)).andReturn(null);



        EasyMock.replay(bookMock);
        EasyMock.replay(studentMock);
        EasyMock.replay(notificationMock);

        libraryService = new LibraryService(bookMock, studentMock, notificationMock);
    }

    @Test
    public void LibraryService_BorrowBook_BorrowBook() {

        BorrowResult result = libraryService.borrowBook(1, 1);
        assertTrue(result.success);
        assertEquals("zxc взял asd", result.message);
    }

    @Test
    public void LibraryService_BorrowBook_StudentNotFound() {
        BorrowResult result = libraryService.borrowBook(3, 1);
        assertFalse(result.success);
        assertEquals("Студент не найден", result.message);
    }

    @Test
    public void LibraryService_BorrowBook_BookNotFound() {
        BorrowResult result = libraryService.borrowBook(1, 3);
        assertFalse(result.success);
        assertEquals("Книга уже занята", result.message);
    }

    @Test
    public void LibraryService_BorrowBook_BookAlreadyBorrowed() {
        BorrowResult result = libraryService.borrowBook(1, 3);
        assertFalse(result.success);
        assertEquals("Книга уже занята", result.message);
    }
}