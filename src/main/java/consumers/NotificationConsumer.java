package consumers;

import com.fasterxml.jackson.databind.ObjectMapper;
import dtos.PostPublishedEvent;
import dtos.PostModerationEvent;
import dtos.ProfileModerationEvent;
import handlers.PostNotificationHandler;
import handlers.PostPublishedHandler;
import handlers.ProfileNotificationHandler;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class NotificationConsumer {
    @Inject
    PostNotificationHandler postNotificationHandler;
    @Inject
    ProfileNotificationHandler profileNotificationHandler;
    @Inject
    PostPublishedHandler postPublishedHandler;
    @Inject
    ObjectMapper objectMapper;

    @Incoming("post-notifications")
    public void onPostNotification(String json) throws Exception {
        PostModerationEvent event =
                objectMapper.readValue(json, PostModerationEvent.class);
        postNotificationHandler.handleEvent(event);
    }

    @Incoming("profile-notifications")
    public void onProfileNotification(String json) throws Exception {
        ProfileModerationEvent event =
                objectMapper.readValue(json, ProfileModerationEvent.class);
        profileNotificationHandler.handleEvent(event);
    }

    @Incoming("new-post-published")
    public void onNewPostNotification(String json) throws Exception {
        PostPublishedEvent event =
                objectMapper.readValue(json, PostPublishedEvent.class);

        postPublishedHandler.handleEvent(event);
    }

}
