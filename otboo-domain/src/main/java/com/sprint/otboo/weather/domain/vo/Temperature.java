package com.sprint.otboo.weather.domain.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record Temperature(
    @Column(name = "temperature_current", nullable = false) double current,
    @Column(name = "temperature_min") Double min,
    @Column(name = "temperature_max") Double max,
    @Column(name = "temperature_diff") Double diff) {
  public Temperature {
    if (min != null && max != null && min > max) {
      throw new IllegalArgumentException("최저 기온은 최고 기온보다 높을 수 없습니다.");
    }
  }
}
