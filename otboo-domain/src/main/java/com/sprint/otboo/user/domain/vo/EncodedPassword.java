package com.sprint.otboo.user.domain.vo;

/** 암호화된 비밀번호. 평문을 담지 않는다. */
public record EncodedPassword(String value) {

  public EncodedPassword {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("비밀번호는 필수입니다.");
    }
  }

  public static EncodedPassword of(String value) {
    return new EncodedPassword(value);
  }

  /** 로그에 해시가 노출되지 않도록 가린다. */
  @Override
  public String toString() {
    return "EncodedPassword[****]";
  }
}
