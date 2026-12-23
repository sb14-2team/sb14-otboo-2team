package com.sprint.otboo.weather.domain;

import com.sprint.otboo.common.BaseEntity;
import com.sprint.otboo.weather.provided.PrecipitationType;
import com.sprint.otboo.weather.provided.SkyStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.Instant;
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

  @Column(name = "grid_x", nullable = false)
  private Integer gridX;

  @Column(name = "grid_y", nullable = false)
  private Integer gridY;

  @Column(name = "forecasted_at", nullable = false)
  private Instant forecastedAt;

  @Column(name = "forecast_at", nullable = false)
  private Instant forecastAt;

  @Enumerated(EnumType.STRING)
  @Column(name = "sky_status", nullable = false, length = 20)
  private SkyStatus skyStatus;

  @Enumerated(EnumType.STRING)
  @Column(name = "precipitation_type", nullable = false, length = 20)
  private PrecipitationType precipitationType;

  @Column(name = "precipitation_amount", nullable = false)
  private Double precipitationAmount;

  @Column(name = "precipitation_probability", nullable = false)
  private Double precipitationProbability;

  @Column(name = "temperature_current", nullable = false)
  private Double temperatureCurrent;

  @Column(name = "temperature_min")
  private Double temperatureMin;

  @Column(name = "temperature_max")
  private Double temperatureMax;

  @Column(name = "temperature_diff")
  private Double temperatureDiff;

  @Column(name = "humidity", nullable = false)
  private Double humidity;

  @Column(name = "humidity_diff")
  private Double humidityDiff;

  @Column(name = "wind_speed", nullable = false)
  private Double windSpeed;

  @Builder
  private Weather(
      Integer gridX,
      Integer gridY,
      Instant forecastedAt,
      Instant forecastAt,
      SkyStatus skyStatus,
      PrecipitationType precipitationType,
      Double precipitationProbability,
      Double precipitationAmount,
      Double temperatureCurrent,
      Double temperatureMin,
      Double temperatureMax,
      Double temperatureDiff,
      Double humidity,
      Double humidityDiff,
      Double windSpeed) {
    this.gridX = gridX;
    this.gridY = gridY;
    this.forecastedAt = forecastedAt;
    this.forecastAt = forecastAt;
    this.skyStatus = skyStatus;
    this.precipitationType = precipitationType;
    this.precipitationProbability = precipitationProbability;
    this.precipitationAmount = precipitationAmount;
    this.temperatureCurrent = temperatureCurrent;
    this.temperatureMax = temperatureMax;
    this.temperatureMin = temperatureMin;
    this.temperatureDiff = temperatureDiff;
    this.humidity = humidity;
    this.humidityDiff = humidityDiff;
    this.windSpeed = windSpeed;
  }
}
