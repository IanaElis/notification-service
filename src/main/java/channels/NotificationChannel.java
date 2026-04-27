package channels;

import dtos.NotificationDto;

public interface NotificationChannel {
    void send(NotificationDto notification);
}
