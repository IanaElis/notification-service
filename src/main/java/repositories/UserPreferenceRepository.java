package repositories;

import entities.UserPreference;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserPreferenceRepository implements PanacheRepository<UserPreference> {
}
