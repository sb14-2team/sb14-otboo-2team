package com.sprint.otboo.directmessage.domain;

import com.sprint.otboo.common.BaseEntity;
import com.sprint.otboo.directmessage.domain.vo.DmKey;
import com.sprint.otboo.directmessage.domain.vo.MessageContent;
import com.sprint.otboo.directmessage.domain.vo.ReceiverId;
import com.sprint.otboo.directmessage.domain.vo.SenderId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
    name = "direct_messages",
    indexes =
        @Index(
            name = "idx_direct_messages_dm_key_created_at_id",
            columnList = "dm_key, created_at, id"))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DirectMessage extends BaseEntity {
  @Column(name = "dm_key", nullable = false, updatable = false, length = 73)
  private DmKey dmKey;

  @Column(name = "sender_id", nullable = false, updatable = false)
  private SenderId senderId;

  @Column(name = "receiver_id", nullable = false, updatable = false)
  private ReceiverId receiverId;

  @Column(nullable = false, updatable = false, columnDefinition = "TEXT")
  private MessageContent content;

  private DirectMessage(SenderId senderId, ReceiverId receiverId, MessageContent content) {
    this.senderId = Objects.requireNonNull(senderId, "보낸 사람은 필수입니다.");
    this.receiverId = Objects.requireNonNull(receiverId, "받는 사람은 필수입니다.");
    this.content = Objects.requireNonNull(content, "메시지 내용은 필수입니다.");
    if (senderId.value().equals(receiverId.value())) {
      throw new IllegalArgumentException("자기 자신에게는 메시지를 보낼 수 없습니다.");
    }
    this.dmKey = DmKey.of(senderId.value(), receiverId.value());
  }

  public static DirectMessage create(
      SenderId senderId, ReceiverId receiverId, MessageContent content) {
    return new DirectMessage(senderId, receiverId, content);
  }
}
