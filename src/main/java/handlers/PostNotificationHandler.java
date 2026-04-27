package handlers;

import dtos.NotificationEvent;
import dtos.PostModerationEvent;
import entities.Notification;
import entities.enums.EventType;
import entities.enums.PayloadType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import services.NotificationService;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
//@HandlesEvent(EventType.POST)
public class PostNotificationHandler implements NotificationHandler<PostModerationEvent> {
    @Inject
    NotificationService notificationService;

    @Override
    public void handleEvent(PostModerationEvent event) {
        Long postId = event.postId();
        String message = event.approved()
                ? "Your post has been published!"
                :  "Your post has been rejected with a comment: " + event.comment();

        Notification notification =
                new Notification(message, PayloadType.POST_ID, postId);
        notification.setUserId(event.userId());

        notificationService.persistAndDispatch(notification);
    }


}
