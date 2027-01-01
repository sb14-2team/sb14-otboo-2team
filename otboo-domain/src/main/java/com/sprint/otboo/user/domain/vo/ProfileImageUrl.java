package com.sprint.otboo.user.domain.vo;

public record ProfileImageUrl(String value) {

  public ProfileImageUrl {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("프로필 이미지 URL은 비어 있을 수 없습니다.");
    }
  }

  public static ProfileImageUrl of(String value) {
    return new ProfileImageUrl(value);
  }
}
