package com.sprint.otboo.user.domain.vo;

/** 1(추위에 민감) ~ 5(더위에 민감). */
public record TemperatureSensitivity(int value) {

  private static final int MIN = 1;
  private static final int MAX = 5;
  private static final int DEFAULT = 3;

  public TemperatureSensitivity {
    if (value < MIN || value > MAX) {
      throw new IllegalArgumentException("온도 민감도는 1 이상 5 이하여야 합니다.");
    }
  }

  public static TemperatureSensitivity of(int value) {
    return new TemperatureSensitivity(value);
  }

  public static TemperatureSensitivity defaultValue() {
    return new TemperatureSensitivity(DEFAULT);
  }
}
