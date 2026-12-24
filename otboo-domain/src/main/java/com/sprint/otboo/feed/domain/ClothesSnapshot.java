package com.sprint.otboo.feed.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.util.List;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Embeddable
public record ClothesSnapshot(
    @Column(name = "clothes_id", nullable = false) UUID clothesId,
    @Column(name = "name", nullable = false) String name,
    @Column(name = "image_url") String imageUrl,
    @Enumerated(EnumType.STRING) @Column(name = "type", nullable = false) ClothesCategory type,
    @JdbcTypeCode(SqlTypes.JSON) @Column(name = "attributes", columnDefinition = "json")
        List<AttributeSnapshot> attributes) {

  public ClothesSnapshot {
    attributes = attributes == null ? List.of() : List.copyOf(attributes);
  }
}
