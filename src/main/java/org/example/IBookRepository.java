package org.example;

public interface IBookRepository {
    Book getBookById(int id);
    void updateBook(Book book);
}