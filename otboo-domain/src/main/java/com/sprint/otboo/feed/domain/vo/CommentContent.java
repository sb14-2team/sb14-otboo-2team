package com.sprint.otboo.feed.domain.vo;

public record CommentContent(String value) {

  public CommentContent {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("댓글 내용은 비어 있을 수 없습니다.");
    }
  }

  public static CommentContent of(String value) {
    return new CommentContent(value);
  }
}
