package com.sprint.otboo.feed.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.feed.domain.vo.FeedId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class FeedIdConverter extends AbstractAttributeConverter<FeedId, UUID> {

  public FeedIdConverter() {
    super(FeedId::value, FeedId::new);
  }
}
