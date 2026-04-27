package entities;

import entities.enums.PayloadType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "message", nullable = false)
    @Size(max = 1000)
    private String message;

    @Column(name = "payload_type")
    @Enumerated(EnumType.STRING)
    private PayloadType payloadType;

    @Column(name = "payload")
    private Long payload;

    @CreationTimestamp
    @Column(name = "created_at",
            nullable = false,
            updatable = false)
    private Instant createdAt;

    @Column(name = "is_read")
    private boolean isRead;

    public Notification() {}

    public Notification(String message, PayloadType payloadType,
                        Long payload) {
        this.message = message;
        this.payloadType = payloadType;
        this.payload = payload;
    }

    public Long getId() {
        return id;
    }
    public Long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getMessage() {
        return message;
    }

    public PayloadType getPayloadType() {
        return payloadType;
    }

    public Long getPayload() {
        return payload;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", userId=" + userId +
                ", message='" + message + '\'' +
                ", payloadType=" + payloadType +
                ", payload=" + payload +
                ", createdAt=" + createdAt +
                ", isRead=" + isRead +
                '}';
    }
}
