package com.sprint.otboo.notification.domain.exception;

import java.util.Map;
import java.util.UUID;

public class NotificationNotFoundException extends NotificationException {

  private NotificationNotFoundException(UUID notificationId) {
    super("알림을 찾을 수 없습니다.", Map.of("notificationId", notificationId));
  }

  public static NotificationNotFoundException withId(UUID notificationId) {
    return new NotificationNotFoundException(notificationId);
  }
}
