package com.sprint.otboo.user.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.user.domain.vo.AccountLock;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class AccountLockConverter extends AbstractAttributeConverter<AccountLock, Boolean> {

  public AccountLockConverter() {
    super(AccountLock::value, AccountLock::new);
  }
}
