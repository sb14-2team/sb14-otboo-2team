package com.sprint.otboo.weather.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class GridTest {

  @ParameterizedTest(name = "{0}")
  @CsvSource({
    "서울시청, 37.5665, 126.9780, 60, 127",
    "부산시청, 35.1796, 129.0756, 98, 76",
    "제주시청, 33.4996, 126.5312, 53, 38"
  })
  @DisplayName("위도와 경도를 기상청 격자로 변환한다")
  void from(String name, double latitude, double longitude, int x, int y) {
    assertThat(Grid.from(latitude, longitude)).isEqualTo(new Grid(x, y));
  }

  @ParameterizedTest(name = "{0}")
  @CsvSource({
    "런던, 51.5074, -0.1278",
    "뉴욕, 40.7128, -74.0060",
    "위도와 경도가 뒤바뀜, 126.9780, 37.5665",
    "없는 위도, -90, 127"
  })
  @DisplayName("예보 범위를 벗어난 좌표는 예외를 던진다")
  void fromOutOfRange(String name, double latitude, double longitude) {
    assertThatThrownBy(() -> Grid.from(latitude, longitude))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
