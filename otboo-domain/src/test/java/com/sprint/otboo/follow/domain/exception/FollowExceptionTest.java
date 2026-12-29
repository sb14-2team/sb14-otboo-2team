package com.sprint.otboo.follow.domain.exception;

import static org.assertj.core.api.Assertions.assertThat;

import com.sprint.otboo.common.DomainException;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FollowExceptionTest {

  @Test
  void 중복_팔로우_예외는_두_사용자_ID를_담는다() {
    UUID followerId = UUID.randomUUID();
    UUID followeeId = UUID.randomUUID();

    DuplicateFollowException e = DuplicateFollowException.of(followerId, followeeId);

    assertThat(e).isInstanceOf(DomainException.class);
    assertThat(e.getDetails())
        .containsEntry("followerId", followerId)
        .containsEntry("followeeId", followeeId);
    assertThat(e.getTimestamp()).isNotNull();
  }

  @Test
  void 중복_팔로우_예외는_원인_예외를_담을_수_있다() {
    RuntimeException cause = new RuntimeException("unique 위반");

    DuplicateFollowException e =
        DuplicateFollowException.of(UUID.randomUUID(), UUID.randomUUID(), cause);

    assertThat(e.getCause()).isSameAs(cause);
  }

  @Test
  void 팔로우_없음_예외는_팔로우_ID를_담는다() {
    UUID followId = UUID.randomUUID();

    assertThat(FollowNotFoundException.of(followId).getDetails())
        .containsEntry("followId", followId);
  }

  @Test
  void 권한_없음_예외는_팔로우_ID와_요청자_ID를_담는다() {
    UUID followId = UUID.randomUUID();
    UUID requesterId = UUID.randomUUID();

    assertThat(FollowForbiddenException.of(followId, requesterId).getDetails())
        .containsEntry("followId", followId)
        .containsEntry("requesterId", requesterId);
  }
}
