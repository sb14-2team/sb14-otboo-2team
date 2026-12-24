package com.sprint.otboo.weather.provided;

import java.util.UUID;

public interface WeatherReader {
  WeatherInfo getById(UUID weatherId);
}
