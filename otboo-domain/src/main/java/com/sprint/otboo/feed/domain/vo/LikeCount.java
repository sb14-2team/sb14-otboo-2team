package com.sprint.otboo.feed.domain.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record LikeCount(@Column(name = "like_count", nullable = false) long value) {

  public LikeCount {
    if (value < 0) {
      throw new IllegalArgumentException("좋아요 수는 0보다 작을 수 없습니다.");
    }
  }

  public static LikeCount zero() {
    return new LikeCount(0);
  }
}
