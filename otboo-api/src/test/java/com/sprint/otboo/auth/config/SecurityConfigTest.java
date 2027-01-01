package com.sprint.otboo.auth.config;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.sprint.otboo.auth.controller.AuthController;
import com.sprint.otboo.auth.provided.AuthUser;
import com.sprint.otboo.auth.security.SecurityErrorHandler;
import com.sprint.otboo.auth.support.WithMockOtbooUser;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@WebMvcTest(AuthController.class)
@Import({
  SecurityConfig.class,
  SecurityErrorHandler.class,
  SecurityConfigTest.ProbeController.class
})
class SecurityConfigTest {

  @Autowired private MockMvc mockMvc;

  @Nested
  @DisplayName("인증")
  class Authentication {

    @Test
    @DisplayName("로그인하지 않고 API를 호출하면 401과 JSON 오류를 응답한다")
    void unauthenticated() throws Exception {
      // when & then
      mockMvc
          .perform(get("/api/probe/me"))
          .andExpect(status().isUnauthorized())
          .andExpect(jsonPath("$.exceptionName").isNotEmpty())
          .andExpect(jsonPath("$.message").value("로그인이 필요합니다."))
          .andExpect(jsonPath("$.details").isMap());
    }

    @Test
    @WithMockOtbooUser
    @DisplayName("로그인한 사용자를 AuthUser로 받는다")
    void principal() throws Exception {
      // when & then
      mockMvc
          .perform(get("/api/probe/me"))
          .andExpect(status().isOk())
          .andExpect(content().string(WithMockOtbooUser.DEFAULT_USER_ID));
    }

    @Test
    @DisplayName("회원가입은 로그인하지 않아도 호출할 수 있다")
    void signUpIsPublic() throws Exception {
      // when & then
      mockMvc.perform(post("/api/users").with(csrf())).andExpect(status().isOk());
    }
  }

  @Nested
  @DisplayName("어드민 권한")
  class Admin {

    @Test
    @WithMockOtbooUser
    @DisplayName("일반 사용자가 어드민 API를 호출하면 403을 응답한다")
    void user() throws Exception {
      // when & then
      mockMvc
          .perform(get("/api/probe/admin"))
          .andExpect(status().isForbidden())
          .andExpect(jsonPath("$.message").value("요청이 거부되었습니다."));
    }

    @Test
    @WithMockOtbooUser(role = "ADMIN")
    @DisplayName("어드민은 어드민 API를 호출할 수 있다")
    void admin() throws Exception {
      // when & then
      mockMvc.perform(get("/api/probe/admin")).andExpect(status().isOk());
    }
  }

  @Nested
  @DisplayName("CSRF")
  class Csrf {

    @Test
    @DisplayName("CSRF 토큰을 자바스크립트가 읽을 수 있는 쿠키로 발급한다")
    void issueToken() throws Exception {
      // when & then
      mockMvc
          .perform(get("/api/auth/csrf-token"))
          .andExpect(status().isNoContent())
          .andExpect(cookie().exists("XSRF-TOKEN"))
          .andExpect(cookie().httpOnly("XSRF-TOKEN", false));
    }

    @Test
    @DisplayName("쿠키와 같은 토큰을 헤더로 보내면 통과한다")
    void validToken() throws Exception {
      // given
      Cookie token =
          mockMvc
              .perform(get("/api/auth/csrf-token"))
              .andReturn()
              .getResponse()
              .getCookie("XSRF-TOKEN");

      // when & then
      mockMvc
          .perform(post("/api/users").cookie(token).header("X-XSRF-TOKEN", token.getValue()))
          .andExpect(status().isOk());
    }

    @Test
    @DisplayName("토큰 없이 변경 요청을 보내면 403을 응답한다")
    void withoutToken() throws Exception {
      // when & then
      mockMvc.perform(post("/api/users")).andExpect(status().isForbidden());
    }
  }

  /** 보안 규칙만 확인하기 위한 테스트용 컨트롤러. */
  @RestController
  static class ProbeController {

    @GetMapping("/api/probe/me")
    String me(@AuthenticationPrincipal AuthUser authUser) {
      return authUser.userId().toString();
    }

    @GetMapping("/api/probe/admin")
    @PreAuthorize("hasRole('ADMIN')")
    void admin() {}

    @PostMapping("/api/users")
    void signUp() {}
  }
}
