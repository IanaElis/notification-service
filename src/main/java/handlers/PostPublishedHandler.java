package handlers;

import dtos.PostPublishedEvent;
import entities.Notification;
import entities.enums.PayloadType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import services.NotificationService;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PostPublishedHandler implements NotificationHandler<PostPublishedEvent>{
    @Inject
    NotificationService notificationService;

    public void handleEvent(PostPublishedEvent event) {
        Long postId = event.postId();

        List<Notification> notifications = new ArrayList<>(event.targetUserId().size());
        String message = "See new post published!";

        for (Long userId : event.targetUserId()) {
            Notification notification =
                    new Notification(message, PayloadType.POST_ID, postId);
            notification.setUserId(userId);
            notifications.add(notification);
        }

        notificationService.persistAndDispatchAll(notifications);
    }
}
