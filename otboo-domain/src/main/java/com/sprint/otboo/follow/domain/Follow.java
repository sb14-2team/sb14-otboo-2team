package com.sprint.otboo.follow.domain;

import com.sprint.otboo.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.UUID;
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
  @Column(name = "follower_id", nullable = false)
  private UUID followerId;

  @Column(name = "followee_id", nullable = false)
  private UUID followeeId;

  public static Follow create(UUID followerId, UUID followeeId) {
    if (followerId.equals(followeeId)) {
      throw new IllegalArgumentException("자기 자신은 팔로우할 수 없습니다.");
    }
    Follow follow = new Follow();
    follow.followerId = followerId;
    follow.followeeId = followeeId;
    return follow;
  }
}
