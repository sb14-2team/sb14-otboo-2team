package com.sprint.otboo.notification.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class TitleTest {

  @Test
  void create() {
    // given
    String val = "title";

    // when
    Title title = Title.of(val);

    // then
    assertThat(title.value()).isEqualTo(val);
  }

  @Test
  void emptyVal() {
    // given
    String val = "";

    // then
    assertThatThrownBy(() -> Title.of(val)).isInstanceOf(IllegalArgumentException.class);
  }
}
