package api;

import dtos.NotificationDto;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.json.JsonNumber;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;
import services.NotificationService;

import java.util.List;

@Path("/notifications")
@Produces(MediaType.APPLICATION_JSON)
@Authenticated
public class NotificationResource {

    @Inject
    NotificationService notificationService;

    @Inject
    JsonWebToken jwt;

    private long userId(){
        Object claim = jwt.getClaim("userid");

        if (claim == null) {
            throw new NotAuthorizedException("Invalid token claims");
        }
        return Long.parseLong(claim.toString());
    }

    @GET
    public List<NotificationDto> getNotifications() {
        return notificationService.getNotificationsPerUser(userId());
    }

    @POST
    @Path("/{id}/read")
    public Response markAsRead(@PathParam("id") Long notificationId) {
        notificationService.markAsRead(notificationId);
        return Response.ok().build();
    }

    @DELETE
    @Path("/delete/{id}")
    public Response deleteNotification(@PathParam("id") Long notificationId) {
        boolean isDeleted = notificationService.removeNotification(notificationId);
        return Response.ok(isDeleted).build();
    }

}
