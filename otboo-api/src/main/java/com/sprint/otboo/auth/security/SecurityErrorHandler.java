package com.sprint.otboo.auth.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

/** 컨트롤러에 도달하기 전 필터에서 거부된 요청을 API 오류 형식(JSON)으로 응답한다. */
@Component
@RequiredArgsConstructor
public class SecurityErrorHandler implements AuthenticationEntryPoint, AccessDeniedHandler {

  private final ObjectMapper objectMapper;

  // 401 : 로그인하지 않음
  @Override
  public void commence(
      HttpServletRequest request, HttpServletResponse response, AuthenticationException exception)
      throws IOException {
    write(response, HttpStatus.UNAUTHORIZED, exception, "로그인이 필요합니다.");
  }

  // 403 : 권한 부족, CSRF 토큰 오류
  @Override
  public void handle(
      HttpServletRequest request, HttpServletResponse response, AccessDeniedException exception)
      throws IOException {
    write(response, HttpStatus.FORBIDDEN, exception, "요청이 거부되었습니다.");
  }

  private void write(
      HttpServletResponse response, HttpStatus status, Exception exception, String message)
      throws IOException {
    response.setStatus(status.value());
    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
    response.setCharacterEncoding(StandardCharsets.UTF_8.name());
    response
        .getWriter()
        .write(
            objectMapper.writeValueAsString(
                new ErrorBody(exception.getClass().getSimpleName(), message, Map.of())));
  }

  // 공통 ErrorResponse가 추가되면 교체한다.
  private record ErrorBody(String exceptionName, String message, Map<String, String> details) {}
}
