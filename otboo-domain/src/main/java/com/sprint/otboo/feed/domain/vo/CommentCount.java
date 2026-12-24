package com.sprint.otboo.feed.domain.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record CommentCount(@Column(name = "comment_count", nullable = false) long value) {

  public CommentCount {
    if (value < 0) {
      throw new IllegalArgumentException("댓글 수는 0보다 작을 수 없습니다.");
    }
  }

  public static CommentCount zero() {
    return new CommentCount(0);
  }
}
