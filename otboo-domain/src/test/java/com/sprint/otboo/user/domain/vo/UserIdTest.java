package com.sprint.otboo.user.domain.vo;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class UserIdTest {

  @Test
  @DisplayName("ID는 필수다")
  void withoutValue() {
    // when & then
    assertThatThrownBy(() -> UserId.of(null)).isInstanceOf(IllegalArgumentException.class);
  }
}
