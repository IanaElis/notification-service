package handlers;

import dtos.ProfileModerationEvent;
import entities.Notification;
import entities.enums.PayloadType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import services.NotificationService;

@ApplicationScoped
public class ProfileNotificationHandler implements
        NotificationHandler<ProfileModerationEvent> {
    @Inject
    NotificationService notificationService;

    @Override
    public void handleEvent(ProfileModerationEvent event) {
        Long userId = event.profileId();
        if(!event.userId().equals(userId)) {
            throw new IllegalArgumentException("User ids must match");
        }

        String message = event.approved()
                ? "Your profile has been approved!"
                : "Your profile has been rejected with a comment: " + event.comment();

        Notification notification = new Notification(message, PayloadType.USER_ID, userId);
        notification.setUserId(event.userId());

        notificationService.persistAndDispatch(notification);
    }
}
