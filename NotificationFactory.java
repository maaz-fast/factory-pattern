public class NotificationFactory {
    public static Notification createNotification(NotificationType type) {
        if (type == null) {
            return null;
        }

        try {
            Class<? extends Notification> notificationClass = type.getNotificationClass();
            return notificationClass.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            // Handle exceptions: InstantiationException, IllegalAccessException,
            // InvocationTargetException, NoSuchMethodException
            System.err.println("Error creating notification: " + e.getMessage());
            return null;
        }
    }
}