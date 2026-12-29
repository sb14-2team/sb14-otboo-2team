package com.sprint.otboo.weather.domain.vo;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.weather.provided.PrecipitationType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class WeatherVoTest {

  @Test
  @DisplayName("최저 기온이 최고 기온보다 높으면 예외를 던진다")
  void temperature() {
    assertThatThrownBy(() -> new Temperature(5.0, 10.0, 3.0, null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  @DisplayName("강수 형태가 없으면 예외를 던진다")
  void precipitationType() {
    assertThatThrownBy(() -> new Precipitation(null, 0.0, 0.0))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  @DisplayName("강수량이 음수이면 예외를 던진다")
  void precipitationAmount() {
    assertThatThrownBy(() -> new Precipitation(PrecipitationType.RAIN, -0.1, 60.0))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @ParameterizedTest
  @ValueSource(doubles = {-1.0, 101.0})
  @DisplayName("강수 확률이 0에서 100 사이가 아니면 예외를 던진다")
  void precipitationProbability(double probability) {
    assertThatThrownBy(() -> new Precipitation(PrecipitationType.RAIN, 1.0, probability))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @ParameterizedTest
  @ValueSource(doubles = {-1.0, 101.0})
  @DisplayName("습도가 0에서 100 사이가 아니면 예외를 던진다")
  void humidity(double current) {
    assertThatThrownBy(() -> new Humidity(current, null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  @DisplayName("풍속이 음수이면 예외를 던진다")
  void windSpeed() {
    assertThatThrownBy(() -> new WindSpeed(-0.1)).isInstanceOf(IllegalArgumentException.class);
  }
}
