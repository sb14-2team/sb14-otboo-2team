package com.sprint.otboo.weather.application;

import com.sprint.otboo.weather.domain.Weather;
import com.sprint.otboo.weather.domain.WeatherRepository;
import com.sprint.otboo.weather.domain.vo.Grid;
import com.sprint.otboo.weather.domain.vo.Humidity;
import com.sprint.otboo.weather.domain.vo.Precipitation;
import com.sprint.otboo.weather.domain.vo.Temperature;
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
    Grid grid = weather.getGrid();
    Precipitation precipitation = weather.getPrecipitation();
    Temperature temperature = weather.getTemperature();
    Humidity humidity = weather.getHumidity();

    return new WeatherInfo(
        weather.getId(),
        grid.x(),
        grid.y(),
        weather.getForecastedAt(),
        weather.getForecastAt(),
        weather.getSkyStatus(),
        new WeatherInfo.Precipitation(
            precipitation.type(), precipitation.amount(), precipitation.probability()),
        new WeatherInfo.Temperature(
            temperature.current(), temperature.diff(), temperature.min(), temperature.max()),
        new WeatherInfo.Humidity(humidity.current(), humidity.diff()),
        weather.getWindSpeed().value());
  }
}
