package com.sprint.otboo.notification.domain;

import com.sprint.otboo.common.BaseEntity;
import com.sprint.otboo.notification.domain.vo.Content;
import com.sprint.otboo.notification.domain.vo.ReceiverId;
import com.sprint.otboo.notification.domain.vo.Title;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.time.Instant;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Notification extends BaseEntity {

  @Column(nullable = false, updatable = false)
  private ReceiverId receiver;

  @Column(nullable = false, updatable = false)
  private Title title;

  @Column(nullable = false, updatable = false, columnDefinition = "TEXT")
  private Content content;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, updatable = false)
  private NotificationType type;

  private Instant readAt;

  private Notification(ReceiverId receiver, Title title, Content content, NotificationType type) {
    this.receiver = Objects.requireNonNull(receiver, "수신자는 필수입니다.");
    this.title = Objects.requireNonNull(title, "제목은 필수입니다.");
    this.content = Objects.requireNonNull(content, "내용은 필수입니다.");
    this.type = Objects.requireNonNull(type, "알림 유형은 필수입니다.");
  }

  public static Notification create(
      ReceiverId receiverId, Title title, Content content, NotificationType type) {
    return new Notification(receiverId, title, content, type);
  }

  public boolean isRead() {
    return readAt != null;
  }

  public boolean isReceiver(ReceiverId receiverId) {
    return receiver.equals(receiverId);
  }

  public void markAsRead(Instant now) {
    Objects.requireNonNull(now, "읽음 시각은 필수입니다.");

    if (isRead()) {
      return;
    }

    this.readAt = now;
  }
}
