package com.sprint.otboo.feed.domain;

import com.sprint.otboo.common.BaseEntity;
import com.sprint.otboo.feed.domain.vo.FeedId;
import com.sprint.otboo.feed.domain.vo.UserId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
    name = "feed_likes",
    uniqueConstraints = @UniqueConstraint(columnNames = {"feed_id", "user_id"}))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FeedLike extends BaseEntity {

  @Column(name = "feed_id", nullable = false)
  private FeedId feedId;

  @Column(name = "user_id", nullable = false)
  private UserId userId;

  private FeedLike(FeedId feedId, UserId userId) {
    this.feedId = Objects.requireNonNull(feedId, "피드는 필수입니다.");
    this.userId = Objects.requireNonNull(userId, "유저는 필수입니다.");
  }

  public static FeedLike create(FeedId feedId, UserId userId) {
    return new FeedLike(feedId, userId);
  }
}
