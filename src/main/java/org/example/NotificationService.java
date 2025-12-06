package org.example;

public interface NotificationService {
    void sendSuccessNotification(String studentName, String bookTitle);
    void sendWarningNotification(String message);
}
