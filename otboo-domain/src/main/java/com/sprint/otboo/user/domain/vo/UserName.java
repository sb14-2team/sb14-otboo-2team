package com.sprint.otboo.user.domain.vo;

public record UserName(String value) {

  public UserName {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("이름은 필수입니다.");
    }
  }

  public static UserName of(String value) {
    return new UserName(value);
  }
}
