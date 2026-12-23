package com.sprint.otboo.feed.domain;

import com.sprint.otboo.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "comments")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Comment extends BaseEntity {
  @Column(nullable = false)
  private UUID feedId;

  @Column(nullable = false)
  private UUID authorId;

  @Column(nullable = false, columnDefinition = "text")
  private String content;

  public static Comment create(UUID feedId, UUID authorId, String content) {
    if (content == null || content.isBlank()) {
      throw new IllegalArgumentException("댓글 내용은 비어 있을 수 없습니다.");
    }
    Comment comment = new Comment();
    comment.feedId = feedId;
    comment.authorId = authorId;
    comment.content = content;
    return comment;
  }
}
