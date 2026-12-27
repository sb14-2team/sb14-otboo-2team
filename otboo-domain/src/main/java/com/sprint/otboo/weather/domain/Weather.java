package com.sprint.otboo.weather.domain;

import com.sprint.otboo.common.BaseEntity;
import com.sprint.otboo.weather.domain.vo.Grid;
import com.sprint.otboo.weather.domain.vo.Humidity;
import com.sprint.otboo.weather.domain.vo.Precipitation;
import com.sprint.otboo.weather.domain.vo.Temperature;
import com.sprint.otboo.weather.domain.vo.WindSpeed;
import com.sprint.otboo.weather.provided.SkyStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.Instant;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
    name = "weathers",
    uniqueConstraints =
        @UniqueConstraint(
            name = "uk_weathers_grid_forecast",
            columnNames = {"grid_x", "grid_y", "forecasted_at", "forecast_at"}))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Weather extends BaseEntity {

  private Grid grid;

  @Column(name = "forecasted_at", nullable = false)
  private Instant forecastedAt;

  @Column(name = "forecast_at", nullable = false)
  private Instant forecastAt;

  @Enumerated(EnumType.STRING)
  @Column(name = "sky_status", nullable = false, length = 20)
  private SkyStatus skyStatus;

  private Precipitation precipitation;

  private Temperature temperature;

  private Humidity humidity;

  private WindSpeed windSpeed;

  @Builder
  private Weather(
      Grid grid,
      Instant forecastedAt,
      Instant forecastAt,
      SkyStatus skyStatus,
      Precipitation precipitation,
      Temperature temperature,
      Humidity humidity,
      WindSpeed windSpeed) {
    this.grid = Objects.requireNonNull(grid, "걱차는 필수입니다.");
    this.forecastedAt = Objects.requireNonNull(forecastedAt, "발표 시각은 필수입니다.");
    this.forecastAt = Objects.requireNonNull(forecastAt, "예보 시각은 필수입니다.");
    this.skyStatus = Objects.requireNonNull(skyStatus, "하늘 상태는 필수입니다.");
    this.precipitation = Objects.requireNonNull(precipitation, "강수 정보는 필수입니다.");
    this.temperature = Objects.requireNonNull(temperature, "기온은 필수입니다.");
    this.humidity = Objects.requireNonNull(humidity, "습도는 필수입니다.");
    this.windSpeed = Objects.requireNonNull(windSpeed, "풍속은 필수입니다.");
  }
}
