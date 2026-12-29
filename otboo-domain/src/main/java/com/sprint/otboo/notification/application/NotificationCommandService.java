package com.sprint.otboo.notification.application;

import com.sprint.otboo.notification.application.provided.command.NotificationCommand;
import com.sprint.otboo.notification.application.required.NotificationRepository;
import com.sprint.otboo.notification.domain.Notification;
import com.sprint.otboo.notification.domain.exception.NotificationNotFoundException;
import com.sprint.otboo.notification.domain.vo.ReceiverId;
import java.time.Instant;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class NotificationCommandService implements NotificationCommand {

  private final NotificationRepository notificationRepository;

  @Transactional
  @Override
  public void markAsRead(UUID notificationId, UUID receiverId) {
    Notification notification =
        notificationRepository
            .findByIdAndReceiver(notificationId, ReceiverId.of(receiverId))
            .orElseThrow(() -> NotificationNotFoundException.withId(notificationId));

    notification.markAsRead(Instant.now());
  }
}
