package com.sprint.otboo.user.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LocationTest {

  @Test
  @DisplayName("행정 구역 이름이 없으면 빈 목록으로 만든다")
  void withoutLocationNames() {
    // when
    Location location = new Location(37.5, 127.0, 60, 127, null);

    // then
    assertThat(location.locationNames()).isEmpty();
  }

  @ParameterizedTest
  @CsvSource({"90.1, 127.0", "-90.1, 127.0", "37.5, 180.1", "37.5, -180.1", "NaN, 127.0"})
  @DisplayName("범위를 벗어난 좌표로는 만들 수 없다")
  void outOfRange(double latitude, double longitude) {
    // when & then
    assertThatThrownBy(() -> new Location(latitude, longitude, 60, 127, null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  @DisplayName("좌표는 필수다")
  void withoutCoordinate() {
    // when & then
    assertThatThrownBy(() -> new Location(null, 127.0, 60, 127, null))
        .isInstanceOf(NullPointerException.class);
  }
}
