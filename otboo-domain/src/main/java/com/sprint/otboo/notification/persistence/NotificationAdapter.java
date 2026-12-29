package com.sprint.otboo.notification.persistence;

import com.sprint.otboo.notification.application.required.NotificationRepository;
import com.sprint.otboo.notification.domain.Notification;
import com.sprint.otboo.notification.domain.vo.ReceiverId;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class NotificationAdapter implements NotificationRepository {

  private final NotificationJpaRepository jpaRepository;

  @Override
  public Optional<Notification> findByIdAndReceiver(UUID id, ReceiverId receiverId) {
    return jpaRepository.findByIdAndReceiver(id, receiverId);
  }

  @Override
  public Notification save(Notification notification) {
    return jpaRepository.save(notification);
  }
}
