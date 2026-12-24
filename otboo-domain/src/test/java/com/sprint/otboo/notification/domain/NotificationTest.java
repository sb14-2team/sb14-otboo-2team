package com.sprint.otboo.notification.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.notification.domain.vo.Content;
import com.sprint.otboo.notification.domain.vo.ReceiverId;
import com.sprint.otboo.notification.domain.vo.Title;
import java.util.UUID;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class NotificationTest {

  private final ReceiverId receiverId = ReceiverId.of(UUID.randomUUID());
  private final Title title = Title.of("new Title");
  private final Content content = Content.of("new Content");
  private final NotificationType type = NotificationType.FEED_COMMENTED;

  @Nested
  class Create {

    @Test
    void create() {
      // when
      Notification notification = Notification.create(receiverId, title, content, type);

      // then
      assertThat(notification.getReceiver()).isEqualTo(receiverId);
      assertThat(notification.getTitle()).isEqualTo(title);
      assertThat(notification.getContent()).isEqualTo(content);
      assertThat(notification.getType()).isEqualTo(type);
      assertThat(notification.getReadAt()).isNull();
    }

    @Test
    void withoutTitle() {
      assertThatThrownBy(() -> Notification.create(receiverId, null, content, type))
          .isInstanceOf(NullPointerException.class);
    }

    @Test
    void withoutContent() {
      assertThatThrownBy(() -> Notification.create(receiverId, title, null, type))
          .isInstanceOf(NullPointerException.class);
    }

    @Test
    void withoutType() {
      assertThatThrownBy(() -> Notification.create(receiverId, title, content, null))
          .isInstanceOf(NullPointerException.class);
    }
  }
}
