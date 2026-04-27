package channels;

import dtos.NotificationDto;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PushNotificationChannel implements NotificationChannel {
    @Override
    public void send(NotificationDto notification) {
        //implementation
        System.out.println("Push notification sent: " + notification);
    }
}
