package com.sprint.otboo.notification.application;

import com.sprint.otboo.notification.application.provided.command.NotificationCommand;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationUseCase {

  private final NotificationCommand notificationCommand;

  public void markAsRead(UUID notificationId, UUID receiverId) {
    notificationCommand.markAsRead(notificationId, receiverId);
  }
}
