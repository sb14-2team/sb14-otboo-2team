package com.sprint.otboo.directmessage.domain.vo;

public record MessageContent(String value) {
  public MessageContent {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("메시지 내용은 비어 있을 수 없습니다.");
    }
  }

  public static MessageContent of(String value) {
    return new MessageContent(value);
  }
}
