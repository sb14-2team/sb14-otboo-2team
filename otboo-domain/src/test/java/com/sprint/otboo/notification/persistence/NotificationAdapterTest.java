package com.sprint.otboo.notification.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.sprint.otboo.config.JpaAuditingConfig;
import com.sprint.otboo.notification.application.required.NotificationRepository;
import com.sprint.otboo.notification.domain.Notification;
import com.sprint.otboo.notification.domain.NotificationType;
import com.sprint.otboo.notification.domain.vo.Content;
import com.sprint.otboo.notification.domain.vo.ReceiverId;
import com.sprint.otboo.notification.domain.vo.Title;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.TestConstructor.AutowireMode;

@DataJpaTest
@Import({JpaAuditingConfig.class, NotificationAdapter.class})
@RequiredArgsConstructor
@TestConstructor(autowireMode = AutowireMode.ALL)
public class NotificationAdapterTest {

  private final NotificationRepository notificationRepository;

  @PersistenceContext private EntityManager em;

  @Test
  void saveAndFind() {
    // given
    ReceiverId receiverId = ReceiverId.of(UUID.randomUUID());
    Notification notification = createNotification(receiverId);

    // when
    Notification saved = notificationRepository.save(notification);

    em.flush();
    em.clear();

    Notification found =
        notificationRepository.findByIdAndReceiver(saved.getId(), receiverId).orElseThrow();

    // then
    assertThat(found.getId()).isEqualTo(saved.getId());
    assertThat(found.getId().version()).isEqualTo(7);
    assertThat(found.getCreatedAt()).isNotNull();
    assertThat(found.getReceiver()).isEqualTo(receiverId);
    assertThat(found.getReadAt()).isNull();
  }

  @Test
  void findByIdAndOtherReceiver() {
    // given
    ReceiverId receiverId = ReceiverId.of(UUID.randomUUID());
    ReceiverId other = ReceiverId.of(UUID.randomUUID());

    Notification saved = notificationRepository.save(createNotification(receiverId));

    em.flush();
    em.clear();

    // when
    Optional<Notification> optional =
        notificationRepository.findByIdAndReceiver(saved.getId(), other);

    // then
    assertThat(optional).isEmpty();
  }

  @Test
  void markAsRead() {
    // given
    ReceiverId receiverId = ReceiverId.of(UUID.randomUUID());

    Notification saved = notificationRepository.save(createNotification(receiverId));

    em.flush();
    em.clear();

    Notification found =
        notificationRepository.findByIdAndReceiver(saved.getId(), receiverId).orElseThrow();
    Instant now = Instant.parse("2026-12-29T17:28:00.00Z");

    // when
    found.markAsRead(now);

    em.flush();
    em.clear();

    // then
    Notification readAfter =
        notificationRepository.findByIdAndReceiver(found.getId(), receiverId).orElseThrow();

    assertThat(readAfter.isRead()).isTrue();
    assertThat(readAfter.getReadAt()).isEqualTo(now);
  }

  private Notification createNotification(ReceiverId receiverId) {
    return Notification.create(
        receiverId,
        Title.of("xx님이 댓글을 달았어요."),
        Content.of("더보기..."),
        NotificationType.FEED_COMMENTED);
  }
}
