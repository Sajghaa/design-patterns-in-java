package main.java.com.designpatterns.factorymethod.notification.creator;

public abstract  class NotificationDispatcher {
    
    
    public  final void dispatch(String recipient, String message) {
        validate(recipient, message);
        rateLimitCheck(recipient);

        Notific notification = createNotification();

        notification.setRecipient(recipient);

    }
}
