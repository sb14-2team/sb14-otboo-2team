package com.sprint.otboo.follow.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;

import com.sprint.otboo.follow.application.provided.FollowCreatedEvent;
import com.sprint.otboo.follow.application.provided.FollowResult;
import com.sprint.otboo.follow.domain.Follow;
import com.sprint.otboo.follow.domain.exception.DuplicateFollowException;
import com.sprint.otboo.follow.domain.vo.FolloweeId;
import com.sprint.otboo.follow.domain.vo.FollowerId;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

@ExtendWith(MockitoExtension.class)
class FollowApplicationServiceTest {

  @Mock private FollowCommandService followCommandService;
  @Mock private ApplicationEventPublisher eventPublisher;
  @InjectMocks private FollowApplicationService followApplicationService;

  private final UUID followerId = UUID.randomUUID();
  private final UUID followeeId = UUID.randomUUID();

  @Test
  void 팔로우하면_결과를_반환하고_이벤트를_발행한다() {
    // given
    Follow follow = Follow.create(FollowerId.of(followerId), FolloweeId.of(followeeId));
    given(followCommandService.create(followerId, followeeId)).willReturn(follow);

    // when
    FollowResult result = followApplicationService.follow(followerId, followeeId);

    // then
    assertThat(result.followerId()).isEqualTo(followerId);
    assertThat(result.followeeId()).isEqualTo(followeeId);

    ArgumentCaptor<FollowCreatedEvent> captor = ArgumentCaptor.forClass(FollowCreatedEvent.class);
    then(eventPublisher).should().publishEvent(captor.capture());
    assertThat(captor.getValue().followerId()).isEqualTo(followerId);
    assertThat(captor.getValue().followeeId()).isEqualTo(followeeId);
  }

  @Test
  void 팔로우_저장에_실패하면_이벤트를_발행하지_않는다() {
    given(followCommandService.create(followerId, followeeId))
        .willThrow(DuplicateFollowException.of(followerId, followeeId));

    assertThatThrownBy(() -> followApplicationService.follow(followerId, followeeId))
        .isInstanceOf(DuplicateFollowException.class);
    then(eventPublisher).should(never()).publishEvent(any());
  }

  @Test
  void 언팔로우는_커맨드_서비스에_위임한다() {
    UUID followId = UUID.randomUUID();

    followApplicationService.unfollow(followId, followerId);

    then(followCommandService).should().delete(followId, followerId);
  }
}
