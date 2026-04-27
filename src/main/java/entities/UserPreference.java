package entities;

import entities.enums.ChannelType;
import jakarta.persistence.*;

import java.util.Set;


@Entity
@Table(name = "user_preferences")
public class UserPreference {
    @Id
    @Column(name = "user_id")
    private Long userId;

    @Enumerated(EnumType.STRING)
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_preferred_channels",
            joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "channel_type")
    private Set<ChannelType> preferredChannels;

    public UserPreference(long userId, Set<ChannelType> preferredChannels) {
        this.userId = userId;
        this.preferredChannels = preferredChannels;
    }

    public UserPreference() {}

    public long getUserId() {
        return userId;
    }

    public Set<ChannelType> getPreferredChannels() {
        return preferredChannels;
    }
}
