package api;

import dtos.NotificationDto;
import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.infrastructure.Infrastructure;
import io.smallrye.mutiny.subscription.MultiEmitter;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import services.NotificationService;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@ApplicationScoped
public class SseConnectionManager {
    @Inject
    NotificationService notificationService;

    private final Map<Long, List<MultiEmitter<? super NotificationDto>>> clients = new ConcurrentHashMap<>();

    public Multi<NotificationDto> register(long userId, Long lastId) {
        Multi<NotificationDto> eventStream =
                Multi.createFrom().emitter((MultiEmitter<? super NotificationDto> emitter) -> {

            if(lastId != null) {
                Uni.createFrom().item(() ->
                                notificationService.missedNotifications(userId, lastId)
                        )
                        .runSubscriptionOn(Infrastructure.getDefaultExecutor())
                        .onItem().transformToMulti(list -> Multi.createFrom().iterable(list))
                        .subscribe().with(
                                emitter::emit,
                                emitter::fail
                        );
            }
            clients.computeIfAbsent(userId, k -> new CopyOnWriteArrayList<>())
                    .add(emitter);

            emitter.onTermination(() -> {
                List<MultiEmitter<? super NotificationDto>> list = clients.get(userId);
                if (list != null) {
                    list.remove(emitter);
                    if (list.isEmpty()) {
                        clients.remove(userId);
                    }
                }
            });
        }).onOverflow().buffer();

        return eventStream;
    }

    public void sendToUser(Long userId, NotificationDto notification) {
        List<MultiEmitter<? super NotificationDto>> emitters = clients.get(userId);

        if (emitters == null) return;

        Iterator<MultiEmitter<? super NotificationDto>> it = emitters.iterator();

        while (it.hasNext()) {
            MultiEmitter<? super NotificationDto> emitter = it.next();
            try {
                emitter.emit(notification);
            } catch (Exception e) {
                it.remove();
            }
        }
    }
}
