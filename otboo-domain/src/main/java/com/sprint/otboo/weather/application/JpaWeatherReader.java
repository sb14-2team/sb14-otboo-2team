package com.sprint.otboo.weather.application;

import com.sprint.otboo.weather.domain.Weather;
import com.sprint.otboo.weather.domain.WeatherRepository;
import com.sprint.otboo.weather.provided.WeatherInfo;
import com.sprint.otboo.weather.provided.WeatherNotFoundException;
import com.sprint.otboo.weather.provided.WeatherReader;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class JpaWeatherReader implements WeatherReader {
  private final WeatherRepository weatherRepository;

  @Override
  public WeatherInfo getById(UUID weatherId) {
    return weatherRepository
        .findById(weatherId)
        .map(this::toInfo)
        .orElseThrow(() -> new WeatherNotFoundException(weatherId));
  }

  private WeatherInfo toInfo(Weather weather) {
    return new WeatherInfo(
        weather.getId(),
        weather.getGridX(),
        weather.getGridY(),
        weather.getForecastedAt(),
        weather.getForecastAt(),
        weather.getSkyStatus(),
        new WeatherInfo.Precipitation(
            weather.getPrecipitationType(),
            weather.getPrecipitationAmount(),
            weather.getPrecipitationProbability()),
        new WeatherInfo.Temperature(
            weather.getTemperatureCurrent(),
            weather.getTemperatureDiff(),
            weather.getTemperatureMin(),
            weather.getTemperatureMax()),
        new WeatherInfo.Humidity(weather.getHumidity(), weather.getHumidityDiff()),
        weather.getWindSpeed());
  }
}
