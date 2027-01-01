package com.sprint.otboo.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  /** 토큰은 본문이 아니라 XSRF-TOKEN 쿠키로 전달한다. */
  @GetMapping("/csrf-token")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void getCsrfToken(CsrfToken csrfToken) {
    // 토큰을 읽어야 쿠키가 발급된다.
    csrfToken.getToken();
  }
}
