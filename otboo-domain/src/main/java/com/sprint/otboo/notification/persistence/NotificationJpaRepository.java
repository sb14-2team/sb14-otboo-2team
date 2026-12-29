package com.sprint.otboo.notification.persistence;

import com.sprint.otboo.notification.domain.Notification;
import com.sprint.otboo.notification.domain.vo.ReceiverId;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

interface NotificationJpaRepository extends JpaRepository<Notification, UUID> {

  Optional<Notification> findByIdAndReceiver(UUID id, ReceiverId receiver);
}
