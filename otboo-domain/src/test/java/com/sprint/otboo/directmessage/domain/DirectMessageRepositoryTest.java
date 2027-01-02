package com.sprint.otboo.directmessage.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.sprint.otboo.config.JpaAuditingConfig;
import com.sprint.otboo.directmessage.domain.vo.DmKey;
import com.sprint.otboo.directmessage.domain.vo.MessageContent;
import com.sprint.otboo.directmessage.domain.vo.ReceiverId;
import com.sprint.otboo.directmessage.domain.vo.SenderId;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Limit;

@DataJpaTest
@Import(JpaAuditingConfig.class)
public class DirectMessageRepositoryTest {
  @Autowired private DirectMessageRepository repository;
  @Autowired private EntityManager em;

  private DirectMessage message(UUID from, UUID to, String content) {
    return DirectMessage.create(SenderId.of(from), ReceiverId.of(to), MessageContent.of(content));
  }

  @Test
  void 두_사람의_대화만_최신순으로_조회한다() {
    UUID me = UUID.randomUUID();
    UUID friend = UUID.randomUUID();
    DirectMessage first = repository.saveAndFlush(message(me, friend, "안녕"));
    DirectMessage second = repository.saveAndFlush(message(friend, me, "반가워"));
    repository.saveAndFlush(message(me, UUID.randomUUID(), "다른 대화"));
    em.clear();

    List<DirectMessage> found =
        repository.findByDmKeyOrderByCreatedAtDescIdDesc(DmKey.of(me, friend), Limit.of(10));

    assertThat(found)
        .extracting(DirectMessage::getId)
        .containsExactly(second.getId(), first.getId());
    assertThat(found.getFirst().getSenderId()).isEqualTo(SenderId.of(friend));
    assertThat(found.getFirst().getReceiverId()).isEqualTo(ReceiverId.of(me));
  }
}
