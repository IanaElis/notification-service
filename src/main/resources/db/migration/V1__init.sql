CREATE TABLE notifications(
                      id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                      user_id BIGINT NOT NULL,
                      message VARCHAR(1000) NOT NULL,
                      payload_type VARCHAR(255),
                      payload BIGINT,
                      is_read BOOLEAN NOT NULL DEFAULT FALSE,
                      created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_notifications_user_unread ON notifications(user_id, is_read, created_at DESC);
CREATE INDEX idx_notifications_user_id_id ON notifications(user_id, id);

CREATE TABLE user_preferences(
    user_id BIGINT PRIMARY KEY
);

CREATE TABLE user_preferred_channels (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id BIGINT NOT NULL
        REFERENCES user_preferences(user_id) ON DELETE CASCADE,
    channel_type VARCHAR(255) NOT NULL,
    UNIQUE (user_id, channel_type)
);