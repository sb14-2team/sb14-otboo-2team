package com.sprint.otboo.directmessage.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.directmessage.domain.vo.ReceiverId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class ReceiverIdConverter extends AbstractAttributeConverter<ReceiverId, UUID> {
  public ReceiverIdConverter() {
    super(ReceiverId::value, ReceiverId::new);
  }
}
