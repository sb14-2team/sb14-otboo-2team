package com.sprint.otboo.follow.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;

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
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

@ExtendWith(MockitoExtension.class)
class FollowCommandServiceTest {

  @Mock private FollowRepository followRepository;
  @InjectMocks private FollowCommandService followCommandService;

  private final UUID followerId = UUID.randomUUID();
  private final UUID followeeId = UUID.randomUUID();

  @Nested
  class 생성 {

    @Test
    void 팔로우를_저장한다() {
      // given
      given(followRepository.existsByFollowerIdAndFolloweeId(any(), any())).willReturn(false);
      given(followRepository.saveAndFlush(any(Follow.class))).willAnswer(inv -> inv.getArgument(0));

      // when
      Follow follow = followCommandService.create(followerId, followeeId);

      // then
      assertThat(follow.getFollowerId()).isEqualTo(FollowerId.of(followerId));
      assertThat(follow.getFolloweeId()).isEqualTo(FolloweeId.of(followeeId));
    }

    @Test
    void 이미_팔로우했으면_예외가_발생한다() {
      given(followRepository.existsByFollowerIdAndFolloweeId(any(), any())).willReturn(true);

      assertThatThrownBy(() -> followCommandService.create(followerId, followeeId))
          .isInstanceOf(DuplicateFollowException.class);
      then(followRepository).should(never()).saveAndFlush(any());
    }

    @Test
    void 동시_요청으로_유니크_제약에_걸리면_중복_예외로_바꾼다() {
      given(followRepository.existsByFollowerIdAndFolloweeId(any(), any())).willReturn(false);
      given(followRepository.saveAndFlush(any(Follow.class)))
          .willThrow(new DataIntegrityViolationException("unique"));

      assertThatThrownBy(() -> followCommandService.create(followerId, followeeId))
          .isInstanceOf(DuplicateFollowException.class)
          .hasCauseInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void 자기_자신을_팔로우하면_예외가_발생한다() {
      given(followRepository.existsByFollowerIdAndFolloweeId(any(), any())).willReturn(false);

      assertThatThrownBy(() -> followCommandService.create(followerId, followerId))
          .isInstanceOf(SelfFollowException.class);
    }
  }

  @Nested
  class 삭제 {

    @Test
    void 본인이_한_팔로우는_삭제한다() {
      Follow follow = Follow.create(FollowerId.of(followerId), FolloweeId.of(followeeId));
      UUID followId = UUID.randomUUID();
      given(followRepository.findById(followId)).willReturn(Optional.of(follow));

      followCommandService.delete(followId, followerId);

      then(followRepository).should().delete(follow);
    }

    @Test
    void 팔로우가_없으면_예외가_발생한다() {
      UUID followId = UUID.randomUUID();
      given(followRepository.findById(followId)).willReturn(Optional.empty());

      assertThatThrownBy(() -> followCommandService.delete(followId, followerId))
          .isInstanceOf(FollowNotFoundException.class);
    }

    @Test
    void 남의_팔로우는_삭제할_수_없다() {
      Follow follow = Follow.create(FollowerId.of(followerId), FolloweeId.of(followeeId));
      UUID followId = UUID.randomUUID();
      given(followRepository.findById(followId)).willReturn(Optional.of(follow));

      assertThatThrownBy(() -> followCommandService.delete(followId, UUID.randomUUID()))
          .isInstanceOf(FollowForbiddenException.class);
      then(followRepository).should(never()).delete(any());
    }
  }
}
