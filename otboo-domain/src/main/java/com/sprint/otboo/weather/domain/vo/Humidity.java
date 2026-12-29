package com.sprint.otboo.weather.domain.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record Humidity(
    @Column(name = "humidity", nullable = false) double current,
    @Column(name = "humidity_diff") Double diff) {
  public Humidity {
    if (current < 0 || current > 100) {
      throw new IllegalArgumentException("습도는 0에서 100 사이여야 합니다.");
    }
  }
}
