package com.sprint.otboo.user.domain.vo;

/** 계정 잠금 여부. */
public record AccountLock(boolean value) {

  public static AccountLock locked() {
    return new AccountLock(true);
  }

  public static AccountLock unlocked() {
    return new AccountLock(false);
  }
}
