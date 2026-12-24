package com.sprint.otboo.weather.provided;

import java.time.Instant;
import java.util.UUID;

public record WeatherInfo(
    UUID weatherId,
    Integer gridX,
    Integer gridY,
    Instant forecastedAt,
    Instant forecastAt,
    SkyStatus skyStatus,
    Precipitation precipitation,
    Temperature temperature,
    Humidity humidity,
    Double windSpeed) {
  public record Precipitation(PrecipitationType type, Double amount, Double probability) {}

  public record Temperature(Double current, Double comparedToDayBefore, Double min, Double max) {}

  public record Humidity(Double current, Double comparedToDayBefore) {}
}
