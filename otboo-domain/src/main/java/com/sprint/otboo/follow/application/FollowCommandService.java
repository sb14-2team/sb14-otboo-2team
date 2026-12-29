package com.sprint.otboo.follow.application;

import com.sprint.otboo.follow.application.provided.FollowCreatedEvent;
import com.sprint.otboo.follow.application.provided.FollowResult;
import com.sprint.otboo.follow.domain.Follow;
import com.sprint.otboo.follow.domain.FollowRepository;
import com.sprint.otboo.follow.domain.exception.DuplicateFollowException;
import com.sprint.otboo.follow.domain.exception.FollowForbiddenException;
import com.sprint.otboo.follow.domain.exception.FollowNotFoundException;
import com.sprint.otboo.follow.domain.vo.FolloweeId;
import com.sprint.otboo.follow.domain.vo.FollowerId;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class FollowCommandService {

  private final FollowRepository followRepository;
  private final ApplicationEventPublisher eventPublisher;

  public FollowResult registerFollow(UUID followerId, UUID followeeId) {
    FollowerId follower = FollowerId.of(followerId);
    FolloweeId followee = FolloweeId.of(followeeId);

    if (followRepository.existsByFollowerIdAndFolloweeId(follower, followee)) {
      throw DuplicateFollowException.of(followerId, followeeId);
    }

    Follow follow = Follow.create(follower, followee);
    try {
      followRepository.saveAndFlush(follow);
    } catch (DataIntegrityViolationException e) {
      throw DuplicateFollowException.of(followerId, followeeId, e);
    }

    eventPublisher.publishEvent(new FollowCreatedEvent(follow.getId(), followerId, followeeId));
    return new FollowResult(follow.getId(), followerId, followeeId);
  }

  public void deleteFollow(UUID followId, UUID requesterId) {
    Follow follow =
        followRepository.findById(followId).orElseThrow(() -> FollowNotFoundException.of(followId));

    if (!follow.isFollower(FollowerId.of(requesterId))) {
      throw FollowForbiddenException.of(followId, requesterId);
    }

    followRepository.delete(follow);
  }
}
