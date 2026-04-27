package dtos;

public class ProfileModerationEvent extends NotificationEvent{
    private Long userId;
    private Long profileId;
    private boolean approved;
    private String comment;

    public ProfileModerationEvent(Long userId, Long profileId, boolean approved,
                                  String comment) {
        this.userId = userId;
        this.profileId = profileId;
        this.approved = approved;
        this.comment = comment;
    }

    public Long userId() {
        return userId;
    }

    public Long profileId() {
        return profileId;
    }

    public boolean approved() {
        return approved;
    }

    public String comment() {
        return comment;
    }
}
