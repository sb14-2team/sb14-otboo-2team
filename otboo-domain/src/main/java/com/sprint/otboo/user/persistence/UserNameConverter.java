package com.sprint.otboo.user.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.user.domain.vo.UserName;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class UserNameConverter extends AbstractAttributeConverter<UserName, String> {

  public UserNameConverter() {
    super(UserName::value, UserName::new);
  }
}
