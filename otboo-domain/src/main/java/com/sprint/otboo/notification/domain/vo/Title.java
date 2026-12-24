package com.sprint.otboo.notification.domain.vo;

public record Title(String value) {

  public Title {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("알림 제목은 필수입니다.");
    }
  }

  public static Title of(String value) {
    return new Title(value);
  }
}
