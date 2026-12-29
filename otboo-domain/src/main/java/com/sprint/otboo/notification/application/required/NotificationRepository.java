package com.sprint.otboo.notification.application.required;

import com.sprint.otboo.notification.domain.Notification;
import com.sprint.otboo.notification.domain.vo.ReceiverId;
import java.util.Optional;
import java.util.UUID;

public interface NotificationRepository {

  Optional<Notification> findByIdAndReceiver(UUID id, ReceiverId receiverId);

  Notification save(Notification notification);
}
