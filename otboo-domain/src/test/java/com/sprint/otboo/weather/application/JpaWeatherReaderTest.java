package com.sprint.otboo.weather.application;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import com.sprint.otboo.config.JpaAuditingConfig;
import com.sprint.otboo.weather.domain.Weather;
import com.sprint.otboo.weather.domain.WeatherRepository;
import com.sprint.otboo.weather.domain.vo.Grid;
import com.sprint.otboo.weather.domain.vo.Humidity;
import com.sprint.otboo.weather.domain.vo.Precipitation;
import com.sprint.otboo.weather.domain.vo.Temperature;
import com.sprint.otboo.weather.domain.vo.WindSpeed;
import com.sprint.otboo.weather.provided.PrecipitationType;
import com.sprint.otboo.weather.provided.SkyStatus;
import com.sprint.otboo.weather.provided.WeatherInfo;
import com.sprint.otboo.weather.provided.WeatherNotFoundException;
import com.sprint.otboo.weather.provided.WeatherReader;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import({JpaAuditingConfig.class, JpaWeatherReader.class})
class JpaWeatherReaderTest {
  @Autowired private WeatherReader weatherReader;
  @Autowired private WeatherRepository weatherRepository;
  @Autowired private EntityManager em;

  @Test
  @DisplayName("저장된 날씨를 ID로 조회한다")
  void getById() {
    Weather saved = weatherRepository.saveAndFlush(weather());
    em.clear();

    WeatherInfo info = weatherReader.getById(saved.getId());

    assertThat(info.weatherId()).isEqualTo(saved.getId());
    assertThat(info.gridX()).isEqualTo(60);
    assertThat(info.gridY()).isEqualTo(127);
    assertThat(info.forecastedAt()).isEqualTo(Instant.parse("2026-12-23T05:00:00Z"));
    assertThat(info.forecastAt()).isEqualTo(Instant.parse("2026-12-23T06:00:00Z"));
    assertThat(info.skyStatus()).isEqualTo(SkyStatus.CLOUDY);
    assertThat(info.precipitation())
        .isEqualTo(new WeatherInfo.Precipitation(PrecipitationType.RAIN, 1.5, 60.0));
    assertThat(info.temperature()).isEqualTo(new WeatherInfo.Temperature(5.0, null, -2.0, 7.0));
    assertThat(info.humidity()).isEqualTo(new WeatherInfo.Humidity(70.0, null));
    assertThat(info.windSpeed()).isEqualTo(3.2);
  }

  @Test
  @DisplayName("날씨가 없으면 예외를 던진다")
  void getByIdNotFound() {
    UUID unknownId = UUID.randomUUID();

    assertThatThrownBy(() -> weatherReader.getById(unknownId))
        .isInstanceOf(WeatherNotFoundException.class)
        .hasMessageContaining(unknownId.toString());
  }

  private Weather weather() {
    return Weather.builder()
        .grid(new Grid(60, 127))
        .forecastedAt(Instant.parse("2026-12-23T05:00:00Z"))
        .forecastAt(Instant.parse("2026-12-23T06:00:00Z"))
        .skyStatus(SkyStatus.CLOUDY)
        .precipitation(new Precipitation(PrecipitationType.RAIN, 1.5, 60.0))
        .temperature(new Temperature(5.0, -2.0, 7.0, null))
        .humidity(new Humidity(70.0, null))
        .windSpeed(new WindSpeed(3.2))
        .build();
  }
}
