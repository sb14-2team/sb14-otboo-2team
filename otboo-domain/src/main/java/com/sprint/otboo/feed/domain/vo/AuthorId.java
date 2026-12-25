package com.sprint.otboo.feed.domain.vo;

import java.util.UUID;

public record AuthorId(UUID value) {

  public AuthorId {
    if (value == null) {
      throw new IllegalArgumentException("작성자 ID는 필수입니다.");
    }
  }

  public static AuthorId of(UUID value) {
    return new AuthorId(value);
  }
}
