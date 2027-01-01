package com.sprint.otboo.auth.provided;

import java.util.Objects;
import java.util.UUID;
import org.springframework.security.core.AuthenticatedPrincipal;

/**
 * 로그인한 사용자. 컨트롤러에서 {@code @AuthenticationPrincipal AuthUser authUser}로 받는다.
 *
 * <p>권한은 이 객체가 아니라 Authentication의 authorities가 관리한다.
 */
public record AuthUser(UUID userId) implements AuthenticatedPrincipal {

  public AuthUser {
    Objects.requireNonNull(userId, "사용자 ID는 필수입니다.");
  }

  @Override
  public String getName() {
    return userId.toString();
  }
}
