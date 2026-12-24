package com.sprint.otboo.notification.domain.vo;

public record Content(String value) {

  public Content {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("알림 내용은 필수입니다.");
    }
  }

  public static Content of(String value) {
    return new Content(value);
  }
}
