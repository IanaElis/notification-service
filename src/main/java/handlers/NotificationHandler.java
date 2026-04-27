package handlers;

import dtos.NotificationEvent;
import jakarta.enterprise.context.ApplicationScoped;

public interface NotificationHandler<T extends NotificationEvent> {
    void handleEvent(T event);
}
