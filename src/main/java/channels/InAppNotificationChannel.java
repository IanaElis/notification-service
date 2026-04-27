package channels;

import api.SseConnectionManager;
import dtos.NotificationDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class InAppNotificationChannel implements NotificationChannel {

    @Inject
    SseConnectionManager manager;

    @Override
    public void send(NotificationDto notification) {
        manager.sendToUser(notification.userId(), notification);
    }
}
