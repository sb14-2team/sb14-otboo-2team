package com.sprint.otboo.notification.application.provided.command;

import java.util.UUID;

public interface NotificationCommand {

  void markAsRead(UUID notificationId, UUID receiverId);
}
