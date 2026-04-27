package repositories;

import entities.Notification;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class NotificationRepository implements PanacheRepository<Notification> {
    public Optional<List<Notification>> findByUserId(long userId) {
        return Optional.ofNullable(find("userId", userId).list());
    }

    public void persistAll(List<Notification> notifications) {
        for (int i = 0; i < notifications.size(); i++) {
            getEntityManager().persist(notifications.get(i));

            if (i % 50 == 0) {
                getEntityManager().flush();
                getEntityManager().clear();
            }
        }
    }

    public List<Notification> missedNotifications(long userId, long lastId) {
        return find("userId = ?1 and id > ?2 order by id asc", userId, lastId)
                .list();
    }
}
