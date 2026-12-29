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
import com.sprint.otboo.follow.domain.FollowRepository;
import com.sprint.otboo.follow.domain.exception.DuplicateFollowException;
import com.sprint.otboo.follow.domain.exception.FollowForbiddenException;
import com.sprint.otboo.follow.domain.exception.FollowNotFoundException;
import com.sprint.otboo.follow.domain.exception.SelfFollowException;
import com.sprint.otboo.follow.domain.vo.FolloweeId;
import com.sprint.otboo.follow.domain.vo.FollowerId;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;

@ExtendWith(MockitoExtension.class)
class FollowCommandServiceTest {

  @Mock private FollowRepository followRepository;
  @Mock private ApplicationEventPublisher eventPublisher;
  @InjectMocks private FollowCommandService followCommandService;

  private final UUID followerId = UUID.randomUUID();
  private final UUID followeeId = UUID.randomUUID();

  @Nested
  class 팔로우_등록 {

    @Test
    void 팔로우를_저장하고_이벤트를_발행한다() {
      // given
      given(followRepository.existsByFollowerIdAndFolloweeId(any(), any())).willReturn(false);

      // when
      FollowResult result = followCommandService.registerFollow(followerId, followeeId);

      // then
      assertThat(result.followerId()).isEqualTo(followerId);
      assertThat(result.followeeId()).isEqualTo(followeeId);
      then(followRepository).should().saveAndFlush(any(Follow.class));

      ArgumentCaptor<FollowCreatedEvent> captor = ArgumentCaptor.forClass(FollowCreatedEvent.class);
      then(eventPublisher).should().publishEvent(captor.capture());
      assertThat(captor.getValue().followerId()).isEqualTo(followerId);
      assertThat(captor.getValue().followeeId()).isEqualTo(followeeId);
    }

    @Test
    void 이미_팔로우했으면_예외가_발생하고_이벤트를_발행하지_않는다() {
      given(followRepository.existsByFollowerIdAndFolloweeId(any(), any())).willReturn(true);

      assertThatThrownBy(() -> followCommandService.registerFollow(followerId, followeeId))
          .isInstanceOf(DuplicateFollowException.class);
      then(followRepository).should(never()).saveAndFlush(any());
      then(eventPublisher).should(never()).publishEvent(any());
    }

    @Test
    void 동시_요청으로_유니크_제약에_걸리면_중복_예외로_바꾼다() {
      given(followRepository.existsByFollowerIdAndFolloweeId(any(), any())).willReturn(false);
      given(followRepository.saveAndFlush(any(Follow.class)))
          .willThrow(new DataIntegrityViolationException("unique"));

      assertThatThrownBy(() -> followCommandService.registerFollow(followerId, followeeId))
          .isInstanceOf(DuplicateFollowException.class)
          .hasCauseInstanceOf(DataIntegrityViolationException.class);
      then(eventPublisher).should(never()).publishEvent(any());
    }

    @Test
    void 자기_자신을_팔로우하면_예외가_발생한다() {
      given(followRepository.existsByFollowerIdAndFolloweeId(any(), any())).willReturn(false);

      assertThatThrownBy(() -> followCommandService.registerFollow(followerId, followerId))
          .isInstanceOf(SelfFollowException.class);
    }
  }

  @Nested
  class 팔로우_삭제 {

    @Test
    void 본인이_한_팔로우는_삭제한다() {
      Follow follow = Follow.create(FollowerId.of(followerId), FolloweeId.of(followeeId));
      UUID followId = UUID.randomUUID();
      given(followRepository.findById(followId)).willReturn(Optional.of(follow));

      followCommandService.deleteFollow(followId, followerId);

      then(followRepository).should().delete(follow);
    }

    @Test
    void 팔로우가_없으면_예외가_발생한다() {
      UUID followId = UUID.randomUUID();
      given(followRepository.findById(followId)).willReturn(Optional.empty());

      assertThatThrownBy(() -> followCommandService.deleteFollow(followId, followerId))
          .isInstanceOf(FollowNotFoundException.class);
    }

    @Test
    void 남의_팔로우는_삭제할_수_없다() {
      Follow follow = Follow.create(FollowerId.of(followerId), FolloweeId.of(followeeId));
      UUID followId = UUID.randomUUID();
      given(followRepository.findById(followId)).willReturn(Optional.of(follow));

      assertThatThrownBy(() -> followCommandService.deleteFollow(followId, UUID.randomUUID()))
          .isInstanceOf(FollowForbiddenException.class);
      then(followRepository).should(never()).delete(any());
    }
  }
}
