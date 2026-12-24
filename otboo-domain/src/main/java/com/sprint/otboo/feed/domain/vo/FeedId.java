package com.sprint.otboo.feed.domain.vo;

import java.util.UUID;

public record FeedId(UUID value) {
  public FeedId {
    if (value == null) {
      throw new IllegalArgumentException("피드 ID는 필수입니다.");
    }
  }

  public static FeedId of(UUID value) {
    return new FeedId(value);
  }
}
