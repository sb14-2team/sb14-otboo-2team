package com.sprint.otboo.notification.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class ContentTest {

  @Test
  void create() {
    // given
    String val = "test";

    // when
    Content content = Content.of(val);

    // then
    assertThat(content.value()).isEqualTo(val);
  }

  @Test
  void emptyVal() {
    // when
    String val = "";

    assertThatThrownBy(() -> Content.of(val)).isInstanceOf(IllegalArgumentException.class);
  }
}
