package api;

import dtos.NotificationDto;
import io.quarkus.security.Authenticated;
import io.smallrye.mutiny.Multi;
import jakarta.inject.Inject;
import jakarta.json.JsonNumber;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.jboss.resteasy.reactive.RestStreamElementType;

@Path("/notifications/stream")
@Authenticated
public class NotificationSseResource {

    @Inject
    SseConnectionManager manager;

    @Inject
    JsonWebToken jwt;

    private long userId(){
        JsonNumber claim = jwt.getClaim("userid");

        if (claim == null) {
            throw new NotAuthorizedException("Invalid token claims");
        }
        return Long.parseLong(claim.toString());
    }

    @GET
    @Produces(MediaType.SERVER_SENT_EVENTS)
    @RestStreamElementType(MediaType.APPLICATION_JSON)
    public Multi<NotificationDto> stream(@QueryParam("lastId") Long lastId) {
        return manager.register(userId(), lastId);
    }
}
