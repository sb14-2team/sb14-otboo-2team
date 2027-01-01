package com.sprint.otboo.auth.config;

import com.sprint.otboo.auth.security.SecurityErrorHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

/** 어드민 API는 여기에 경로를 추가하지 않고 메서드에 {@code @PreAuthorize("hasRole('ADMIN')")}를 붙인다. */
@Configuration(proxyBeanMethods = false)
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

  @Bean
  SecurityFilterChain apiSecurityFilterChain(HttpSecurity http, SecurityErrorHandler errorHandler)
      throws Exception {
    return http
        // XSRF-TOKEN 쿠키, X-XSRF-TOKEN 헤더
        .csrf(CsrfConfigurer::spa)
        .sessionManagement(
            session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .formLogin(AbstractHttpConfigurer::disable)
        .httpBasic(AbstractHttpConfigurer::disable)
        .logout(AbstractHttpConfigurer::disable)
        .requestCache(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(auth ->
            auth.requestMatchers(HttpMethod.GET, "/api/auth/csrf-token")
                .permitAll()
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/users",
                    "/api/auth/sign-in",
                    "/api/auth/refresh",
                    "/api/auth/reset-password")
                .permitAll()
                .requestMatchers("/api/**")
                .authenticated()
                .requestMatchers("/actuator/health/**")
                .permitAll()
                .requestMatchers("/actuator/**")
                .hasRole("ADMIN")
                // 프론트엔드 정적 리소스, WebSocket 핸드셰이크
                .anyRequest()
                .permitAll())
        .exceptionHandling(exception ->
            exception.authenticationEntryPoint(errorHandler).accessDeniedHandler(errorHandler))
        .build();
  }

  /** H2 콘솔은 iframe과 자체 폼을 사용하므로 로컬 프로필에서만 CSRF와 프레임 제한을 푼다. */
  @Bean
  @Order(1)
  @Profile("h2")
  SecurityFilterChain h2ConsoleSecurityFilterChain(HttpSecurity http) throws Exception {
    return http.securityMatcher("/h2-console/**")
        .csrf(AbstractHttpConfigurer::disable)
        .headers(headers -> headers.frameOptions(FrameOptionsConfig::sameOrigin))
        .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
        .build();
  }
}
