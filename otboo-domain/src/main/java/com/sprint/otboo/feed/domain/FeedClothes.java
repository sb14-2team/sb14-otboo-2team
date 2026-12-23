package com.sprint.otboo.feed.domain;

import com.sprint.otboo.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(
    name = "feed_clothes",
    uniqueConstraints = @UniqueConstraint(columnNames = {"feed_id", "clothes_id"}))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FeedClothes extends BaseEntity {

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "feed_id")
  private Feed feed;

  @Column(name = "clothes_id", nullable = false)
  private UUID clothesId;

  @Column(nullable = false)
  private String name;

  private String imageUrl;

  @Column(nullable = false)
  private String type;

  @JdbcTypeCode(SqlTypes.JSON)
  @Column(columnDefinition = "json")
  private List<AttributeSnapshot> attributes = new ArrayList<>();

  public static FeedClothes snapshot(
      UUID clothesId,
      String name,
      String imageUrl,
      String type,
      List<AttributeSnapshot> attributes) {
    FeedClothes snapshot = new FeedClothes();
    snapshot.clothesId = clothesId;
    snapshot.name = name;
    snapshot.imageUrl = imageUrl;
    snapshot.type = type;
    snapshot.attributes = attributes == null ? new ArrayList<>() : new ArrayList<>(attributes);
    return snapshot;
  }

  void assignFeed(Feed feed) {
    this.feed = feed;
  }
}
