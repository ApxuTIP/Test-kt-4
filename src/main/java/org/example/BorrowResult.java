package org.example;

public class BorrowResult {
    public boolean success;
    public String message;

    public BorrowResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
