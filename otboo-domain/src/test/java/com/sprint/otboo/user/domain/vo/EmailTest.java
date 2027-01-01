package com.sprint.otboo.user.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class EmailTest {

  @Test
  @DisplayName("앞뒤 공백을 제거하고 소문자로 통일한다")
  void normalize() {
    // given
    String value = " Woody@Otboo.IO ";

    // when
    Email email = Email.of(value);

    // then
    assertThat(email.value()).isEqualTo("woody@otboo.io");
  }

  @ParameterizedTest
  @NullSource
  @ValueSource(strings = {"", " ", "woody", "@otboo.io", "woody@", "wo ody@otboo.io", "a@b@c"})
  @DisplayName("비어 있거나 형식이 잘못된 이메일은 만들 수 없다")
  void invalid(String value) {
    // when & then
    assertThatThrownBy(() -> Email.of(value)).isInstanceOf(IllegalArgumentException.class);
  }
}
