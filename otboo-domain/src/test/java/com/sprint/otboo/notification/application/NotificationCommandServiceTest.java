package com.sprint.otboo.notification.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

import com.sprint.otboo.notification.application.required.NotificationRepository;
import com.sprint.otboo.notification.domain.Notification;
import com.sprint.otboo.notification.domain.NotificationType;
import com.sprint.otboo.notification.domain.exception.NotificationNotFoundException;
import com.sprint.otboo.notification.domain.vo.Content;
import com.sprint.otboo.notification.domain.vo.ReceiverId;
import com.sprint.otboo.notification.domain.vo.Title;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class NotificationCommandServiceTest {

  @Mock private NotificationRepository notificationRepository;

  @InjectMocks private NotificationCommandService notificationCommandService;

  private final UUID notificationId = UUID.randomUUID();
  private final UUID receiverId = UUID.randomUUID();

  @Test
  void markAsRead() {
    // given
    Notification notification = createNotification();

    given(notificationRepository.findByIdAndReceiver(notificationId, ReceiverId.of(receiverId)))
        .willReturn(Optional.of(notification));

    // when
    notificationCommandService.markAsRead(notificationId, receiverId);

    // then
    assertThat(notification.isRead()).isTrue();
    assertThat(notification.getReadAt()).isNotNull();

    verify(notificationRepository).findByIdAndReceiver(notificationId, ReceiverId.of(receiverId));
  }

  @Test
  void notificationNotFound() {
    // given
    given(notificationRepository.findByIdAndReceiver(notificationId, ReceiverId.of(receiverId)))
        .willReturn(Optional.empty());

    // when&then
    assertThatThrownBy(() -> notificationCommandService.markAsRead(notificationId, receiverId))
        .isInstanceOf(NotificationNotFoundException.class)
        .hasMessage("알림을 찾을 수 없습니다.");

    verify(notificationRepository).findByIdAndReceiver(notificationId, ReceiverId.of(receiverId));
  }

  @Test
  void alreadyReadNotification() {
    // given
    Notification notification = createNotification();

    Instant readAt = Instant.parse("2026-12-29T14:00:00Z");

    notification.markAsRead(readAt);

    given(notificationRepository.findByIdAndReceiver(notificationId, ReceiverId.of(receiverId)))
        .willReturn(Optional.of(notification));

    // when
    notificationCommandService.markAsRead(notificationId, receiverId);

    // then
    assertThat(notification.getReadAt()).isEqualTo(readAt);
  }

  private Notification createNotification() {
    return Notification.create(
        ReceiverId.of(receiverId),
        Title.of("comment"),
        Content.of("더보기...."),
        NotificationType.FEED_COMMENTED);
  }
}
