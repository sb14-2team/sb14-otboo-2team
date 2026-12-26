package com.sprint.otboo.weather.provided;

import java.util.UUID;

public class WeatherNotFoundException extends RuntimeException {
  public WeatherNotFoundException(UUID weatherId) {
    super("날씨를 찾을 수 없습니다. weatherId=" + weatherId);
  }
}
