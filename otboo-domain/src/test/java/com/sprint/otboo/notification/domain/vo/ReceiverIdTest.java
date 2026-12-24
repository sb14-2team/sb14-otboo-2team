package com.sprint.otboo.notification.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.UUID;
import org.junit.jupiter.api.Test;

public class ReceiverIdTest {

  @Test
  void create() {
    // given
    UUID val = UUID.randomUUID();

    // when
    ReceiverId receiverId = ReceiverId.of(val);

    // then
    assertThat(receiverId.value()).isEqualTo(val);
  }

  @Test
  void nullVal() {

    assertThatThrownBy(() -> ReceiverId.of(null)).isInstanceOf(IllegalArgumentException.class);
  }
}
