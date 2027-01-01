package com.sprint.otboo.user.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class EncodedPasswordTest {

  @Test
  @DisplayName("값을 그대로 보관한다")
  void create() {
    // given
    String value = "encoded";

    // when
    EncodedPassword encodedPassword = EncodedPassword.of(value);

    // then
    assertThat(encodedPassword.value()).isEqualTo(value);
  }

  @ParameterizedTest
  @NullSource
  @ValueSource(strings = {"", " "})
  @DisplayName("비어 있는 값으로는 만들 수 없다")
  void blank(String value) {
    // when & then
    assertThatThrownBy(() -> EncodedPassword.of(value))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  @DisplayName("문자열로 출력해도 비밀번호가 드러나지 않는다")
  void masked() {
    // given
    EncodedPassword encodedPassword = EncodedPassword.of("encoded");

    // when
    String printed = encodedPassword.toString();

    // then
    assertThat(printed).doesNotContain("encoded");
  }
}
