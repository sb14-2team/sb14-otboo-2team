package com.sprint.otboo.follow.domain;

import com.sprint.otboo.common.BaseEntity;
import com.sprint.otboo.follow.domain.exception.SelfFollowException;
import com.sprint.otboo.follow.domain.vo.FolloweeId;
import com.sprint.otboo.follow.domain.vo.FollowerId;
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
    name = "follows",
    uniqueConstraints = @UniqueConstraint(columnNames = {"follower_id", "followee_id"}))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Follow extends BaseEntity {
  @Column(name = "follower_id", nullable = false, updatable = false)
  private FollowerId followerId;

  @Column(name = "followee_id", nullable = false, updatable = false)
  private FolloweeId followeeId;

  private Follow(FollowerId followerId, FolloweeId followeeId) {
    this.followerId = Objects.requireNonNull(followerId, "팔로우하는 사람은 필수입니다.");
    this.followeeId = Objects.requireNonNull(followeeId, "팔로우받는 사람은 필수입니다.");
    if (followerId.value().equals(followeeId.value())) {
      throw SelfFollowException.of(followerId.value());
    }
  }

  public static Follow create(FollowerId followerId, FolloweeId followeeId) {
    return new Follow(followerId, followeeId);
  }

  public boolean isFollower(FollowerId requesterId) {
    return followerId.equals(requesterId);
  }
}
