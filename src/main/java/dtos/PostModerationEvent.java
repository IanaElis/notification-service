package dtos;

public class PostModerationEvent extends NotificationEvent{
    private final Long userId;
    private final Long postId;
    private final boolean approved;
    private final String comment;

    public PostModerationEvent(Long userId, Long postId, boolean approved,
            String comment) {
        this.userId = userId;
        this.postId = postId;
        this.approved = approved;
        this.comment = comment;
    }

    public Long userId() {
        return userId;
    }

    public Long postId() {
        return postId;
    }

    public boolean approved() {
        return approved;
    }

    public String comment() {
        return comment;
    }
}
