package com.sprint.otboo.user.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class UserNameTest {

  @Test
  @DisplayName("값을 그대로 보관한다")
  void create() {
    // given
    String value = "우디";

    // when
    UserName userName = UserName.of(value);

    // then
    assertThat(userName.value()).isEqualTo(value);
  }

  @ParameterizedTest
  @NullSource
  @ValueSource(strings = {"", " "})
  @DisplayName("비어 있는 값으로는 만들 수 없다")
  void blank(String value) {
    // when & then
    assertThatThrownBy(() -> UserName.of(value)).isInstanceOf(IllegalArgumentException.class);
  }
}
