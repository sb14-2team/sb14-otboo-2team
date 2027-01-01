package com.sprint.otboo.user.domain.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Locale;
import java.util.regex.Pattern;

/** 목록 조회에서 부분 검색과 정렬이 필요하므로 컨버터 대신 Embeddable로 매핑한다. */
@Embeddable
public record Email(@Column(name = "email", nullable = false) String value) {

  private static final Pattern FORMAT = Pattern.compile("^[^\\s@]+@[^\\s@]+$");

  public Email {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("이메일은 필수입니다.");
    }
    value = value.strip().toLowerCase(Locale.ROOT);
    if (!FORMAT.matcher(value).matches()) {
      throw new IllegalArgumentException("이메일 형식이 올바르지 않습니다.");
    }
  }

  public static Email of(String value) {
    return new Email(value);
  }
}
