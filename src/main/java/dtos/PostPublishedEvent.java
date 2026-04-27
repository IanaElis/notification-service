package dtos;

import java.util.List;

public class PostPublishedEvent extends NotificationEvent {
    private List<Long> targetUserId;
    private Long postId;

    public PostPublishedEvent(List<Long> targetUserId, Long postId
    ) {
        this.targetUserId = targetUserId;
        this.postId = postId;
    }

    public List<Long> targetUserId() {
        return targetUserId;
    }

    public Long postId() {
        return postId;
    }
}
