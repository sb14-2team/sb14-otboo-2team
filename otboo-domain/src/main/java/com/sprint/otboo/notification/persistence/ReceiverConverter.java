package com.sprint.otboo.notification.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.notification.domain.vo.ReceiverId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class ReceiverConverter extends AbstractAttributeConverter<ReceiverId, UUID> {

  public ReceiverConverter() {
    super(ReceiverId::value, ReceiverId::new);
  }
}
