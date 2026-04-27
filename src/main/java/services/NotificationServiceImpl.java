package services;

import dtos.NotificationDto;
import entities.Notification;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import mappers.NotificationMapper;
import repositories.NotificationRepository;

import java.util.List;

@ApplicationScoped
public class NotificationServiceImpl implements NotificationService {
    @Inject
    NotificationRepository notificationRepository;

    @Inject
    ChannelDispatcher channelDispatcher;
    @Inject
    NotificationMapper mapper;

    @Transactional
    @Override
    public void persistAndDispatch(Notification notification) {
        notificationRepository.persistAndFlush(notification);
        channelDispatcher.dispatch(mapper.toDto(notification));
    }

    @Transactional
    @Override
    public void persistAndDispatchAll(List<Notification> notifications) {
        notificationRepository.persist(notifications);
        List<NotificationDto> dtos = mapper.toDtoList(notifications);
        channelDispatcher.dispatchBulk(dtos);
    }

    @Override
    public List<NotificationDto> getNotificationsPerUser(long userId) {
        List<Notification> notifications =
                notificationRepository.findByUserId(userId).orElseThrow(
                        () -> new NotFoundException("User not found"));

        List<NotificationDto> dtos = mapper.toDtoList(notifications);
        return dtos;
    }

    @Transactional
    @Override
    public void markAsRead(Long notificationId) {
        Notification notification = findById(notificationId);
        if(notification != null) {
            notification.setRead(true);
        }
    }

    @Override
    public boolean removeNotification(long notificationId) {
        return notificationRepository.deleteById(notificationId);
    }

    @Override
    public List<NotificationDto> missedNotifications(long userId, long lastId) {
        List<Notification> missedNotifications =
                notificationRepository.missedNotifications(userId, lastId);
        return mapper.toDtoList(missedNotifications);
    }

    private Notification findById(long notificationId) throws NotFoundException {
        return notificationRepository.findByIdOptional(notificationId)
                        .orElseThrow(() -> new NotFoundException("Notification not found"));
    }
}
