package com.sprint.otboo.feed.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.feed.domain.vo.AuthorId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class AuthorIdConverter extends AbstractAttributeConverter<AuthorId, UUID> {

  public AuthorIdConverter() {
    super(AuthorId::value, AuthorId::new);
  }
}
