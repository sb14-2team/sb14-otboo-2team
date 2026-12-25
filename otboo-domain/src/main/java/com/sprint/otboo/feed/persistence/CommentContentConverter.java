package com.sprint.otboo.feed.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.feed.domain.vo.CommentContent;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class CommentContentConverter extends AbstractAttributeConverter<CommentContent, String> {

  public CommentContentConverter() {
    super(CommentContent::value, CommentContent::new);
  }
}
