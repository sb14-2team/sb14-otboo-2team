package com.sprint.otboo.feed.domain;

import com.sprint.otboo.common.BaseEntity;
import com.sprint.otboo.feed.domain.vo.AuthorId;
import com.sprint.otboo.feed.domain.vo.CommentContent;
import com.sprint.otboo.feed.domain.vo.FeedId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "comments")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Comment extends BaseEntity {
  @Column(nullable = false)
  private FeedId feedId;

  @Column(nullable = false)
  private AuthorId authorId;

  @Column(nullable = false, columnDefinition = "text")
  private CommentContent content;

  private Comment(FeedId feedId, AuthorId authorId, CommentContent content) {
    this.feedId = Objects.requireNonNull(feedId, "피드는 필수입니다.");
    this.authorId = Objects.requireNonNull(authorId, "작성자는 필수입니다.");
    this.content = Objects.requireNonNull(content, "댓글 내용은 필수입니다.");
  }

  public static Comment create(FeedId feedId, AuthorId authorId, CommentContent content) {
    return new Comment(feedId, authorId, content);
  }
}
