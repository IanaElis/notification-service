package services;

import dtos.NotificationDto;
import entities.Notification;
import jakarta.transaction.Transactional;

import java.util.List;

public interface NotificationService {
    void persistAndDispatch(Notification notification);
    void persistAndDispatchAll(List<Notification> notifications);
    List<NotificationDto> getNotificationsPerUser(long userId);
    void markAsRead(Long notificationId);

    boolean removeNotification(long notificationId);
    List<NotificationDto> missedNotifications(long userId, long lastId);
}
