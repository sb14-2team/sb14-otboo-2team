package com.sprint.otboo.follow.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.follow.domain.vo.FollowerId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class FollowerIdConverter extends AbstractAttributeConverter<FollowerId, UUID> {

  public FollowerIdConverter() {
    super(FollowerId::value, FollowerId::new);
  }
}
