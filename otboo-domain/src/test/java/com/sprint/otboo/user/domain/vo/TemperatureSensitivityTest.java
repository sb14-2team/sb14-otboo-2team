package com.sprint.otboo.user.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class TemperatureSensitivityTest {

  @ParameterizedTest
  @ValueSource(ints = {1, 5})
  @DisplayName("1부터 5까지 만들 수 있다")
  void inRange(int value) {
    // when
    TemperatureSensitivity sensitivity = TemperatureSensitivity.of(value);

    // then
    assertThat(sensitivity.value()).isEqualTo(value);
  }

  @ParameterizedTest
  @ValueSource(ints = {0, 6})
  @DisplayName("1~5를 벗어나면 만들 수 없다")
  void outOfRange(int value) {
    // when & then
    assertThatThrownBy(() -> TemperatureSensitivity.of(value))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
