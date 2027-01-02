package com.sprint.otboo.directmessage.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.directmessage.domain.vo.SenderId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class SenderIdConverter extends AbstractAttributeConverter<SenderId, UUID> {
  public SenderIdConverter() {
    super(SenderId::value, SenderId::new);
  }
}
