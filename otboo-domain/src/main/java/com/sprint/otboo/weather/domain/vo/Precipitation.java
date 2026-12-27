package com.sprint.otboo.weather.domain.vo;

import com.sprint.otboo.weather.provided.PrecipitationType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Embeddable
public record Precipitation(
    @Enumerated(EnumType.STRING) @Column(name = "precipitation_type", nullable = false, length = 20)
        PrecipitationType type,
    @Column(name = "precipitation_amount", nullable = false) double amount,
    @Column(name = "precipitation_probability", nullable = false) double probability) {
  public Precipitation {
    if (type == null) {
      throw new IllegalArgumentException("강수 형태는 필수입니다.");
    }
    if (amount < 0) {
      throw new IllegalArgumentException("강수량은 0보다 작을 수 없습니다.");
    }
    if (probability < 0 || probability > 100) {
      throw new IllegalArgumentException("강수 확률은 0에서 100 사이여야 합니다.");
    }
  }
}
