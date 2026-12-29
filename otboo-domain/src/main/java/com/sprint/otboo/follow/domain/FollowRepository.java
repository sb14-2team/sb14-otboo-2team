package com.sprint.otboo.follow.domain;

import com.sprint.otboo.follow.domain.vo.FolloweeId;
import com.sprint.otboo.follow.domain.vo.FollowerId;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FollowRepository extends JpaRepository<Follow, UUID> {
  boolean existsByFollowerIdAndFolloweeId(FollowerId followerId, FolloweeId followeeId);
}
