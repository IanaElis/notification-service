package api;

import consumers.NotificationConsumer;
import dtos.PostModerationEvent;
import dtos.PostPublishedEvent;
import dtos.ProfileModerationEvent;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/test")
public class TestResource {
    @Inject
    NotificationConsumer consumer;

    @GET
    public Response test() throws Exception {
        PostModerationEvent e = new PostModerationEvent(4L, 1L, true, null);
        consumer.onPostNotification(String.valueOf(e));
        PostPublishedEvent e1 = new PostPublishedEvent(List.of(4L), 2L);
        consumer.onNewPostNotification(e1.toString());
        ProfileModerationEvent e2 = new ProfileModerationEvent(4L, 4L, false, "your profile changes have been rejected");
        consumer.onProfileNotification(String.valueOf(e2));
        return Response.ok().build();
    }
}
