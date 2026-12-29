package com.sprint.otboo.weather.domain.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record WindSpeed(@Column(name = "wind_speed", nullable = false) double value) {
  public WindSpeed {
    if (value < 0) {
      throw new IllegalArgumentException("풍속은 0보다 작을 수 없습니다.");
    }
  }
}
