package com.sprint.otboo.feed.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.feed.domain.vo.UserId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class UserIdConverter extends AbstractAttributeConverter<UserId, UUID> {

  public UserIdConverter() {
    super(UserId::value, UserId::new);
  }
}
