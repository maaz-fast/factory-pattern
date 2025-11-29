public enum NotificationType {
    EMAIL(EmailNotification.class),
    SMS(SMSNotification.class),
    PUSH(PushNotification.class);

    private final Class<? extends Notification> notificationClass;

    NotificationType(Class<? extends Notification> notificationClass) {
        this.notificationClass = notificationClass;
    }

    public Class<? extends Notification> getNotificationClass() {
        return notificationClass;
    }
}