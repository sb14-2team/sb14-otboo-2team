package com.sprint.otboo.common;

import jakarta.persistence.AttributeConverter;
import java.util.function.Function;

public abstract class AbstractAttributeConverter<T, V> implements AttributeConverter<T, V> {

  private final Function<T, V> extractor;
  private final Function<V, T> creator;


  protected AbstractAttributeConverter(Function<T, V> extractor, Function<V, T> creator) {
    this.extractor = extractor;
    this.creator = creator;
  }

  @Override
  public V convertToDatabaseColumn(T attribute) {
    return attribute == null ? null : extractor.apply(attribute);
  }

  @Override
  public T convertToEntityAttribute(V dbData) {
    return dbData == null ? null : creator.apply(dbData);
  }

}
