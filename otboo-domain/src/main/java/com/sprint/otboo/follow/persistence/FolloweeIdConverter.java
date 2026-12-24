package com.sprint.otboo.follow.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.follow.domain.vo.FolloweeId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class FolloweeIdConverter extends AbstractAttributeConverter<FolloweeId, UUID> {

  public FolloweeIdConverter() {
    super(FolloweeId::value, FolloweeId::new);
  }
}
