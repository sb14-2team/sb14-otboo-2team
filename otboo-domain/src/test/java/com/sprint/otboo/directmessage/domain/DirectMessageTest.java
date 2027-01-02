package com.sprint.otboo.directmessage.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.directmessage.domain.vo.DmKey;
import com.sprint.otboo.directmessage.domain.vo.MessageContent;
import com.sprint.otboo.directmessage.domain.vo.ReceiverId;
import com.sprint.otboo.directmessage.domain.vo.SenderId;
import java.util.UUID;
import org.junit.jupiter.api.Test;

public class DirectMessageTest {
  private final UUID me = UUID.randomUUID();
  private final UUID friend = UUID.randomUUID();
  private final MessageContent content = MessageContent.of("안녕");

  @Test
  void 메시지를_만들면_DM_Key도_정해진다() {
    DirectMessage message = DirectMessage.create(SenderId.of(me), ReceiverId.of(friend), content);

    assertThat(message.getContent()).isEqualTo(content);
    assertThat(message.getDmKey()).isEqualTo(DmKey.of(me, friend));
  }

  @Test
  void 자기_자신에게는_보낼_수_없다() {
    assertThatThrownBy(() -> DirectMessage.create(SenderId.of(me), ReceiverId.of(me), content))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void 빈_내용은_만들_수_없다() {
    assertThatThrownBy(() -> MessageContent.of(" ")).isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void 보낸_사람과_받는_사람_ID는_필수다() {
    assertThatThrownBy(() -> SenderId.of(null)).isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> ReceiverId.of(null)).isInstanceOf(IllegalArgumentException.class);
  }
}
