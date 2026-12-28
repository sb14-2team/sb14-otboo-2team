package com.sprint.otboo.follow.application;

import com.sprint.otboo.follow.application.provided.FollowCreatedEvent;
import com.sprint.otboo.follow.application.provided.FollowResult;
import com.sprint.otboo.follow.domain.Follow;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class FollowApplicationService {

  private final FollowCommandService followCommandService;
  private final ApplicationEventPublisher eventPublisher;

  public FollowResult follow(UUID followerId, UUID followeeId) {
    // TODO: UserReader 생기면 followee가 실제 사용자인지 확인
    Follow follow = followCommandService.create(followerId, followeeId);

    eventPublisher.publishEvent(new FollowCreatedEvent(follow.getId(), followerId, followeeId));
    return new FollowResult(follow.getId(), followerId, followeeId);
  }

  public void unfollow(UUID followId, UUID requesterId) {
    followCommandService.delete(followId, requesterId);
  }
}
