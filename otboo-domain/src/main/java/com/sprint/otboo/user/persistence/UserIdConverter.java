package com.sprint.otboo.user.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.user.domain.vo.UserId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class UserIdConverter extends AbstractAttributeConverter<UserId, UUID> {

  public UserIdConverter() {
    super(UserId::value, UserId::new);
  }
}
