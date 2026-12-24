package com.sprint.otboo.feed.domain;

import com.sprint.otboo.common.BaseUpdatableEntity;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Feeds")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Feed extends BaseUpdatableEntity {
  @Column(nullable = false)
  private UUID authorId;

  @Column(nullable = false)
  private UUID weatherId;

  @Column(columnDefinition = "text")
  private String content;

  @Column(nullable = false)
  private long likeCount;

  @Column(nullable = false)
  private int commentCount;

  @ElementCollection
  @CollectionTable(name = "feed_clothes", joinColumns = @JoinColumn(name = "feed_id"))
  private List<ClothesSnapshot> clothes = new ArrayList<>();

  private Feed(UUID authorId, UUID weatherId, String content) {
    this.authorId = authorId;
    this.weatherId = weatherId;
    this.content = content;
  }

  public static Feed create(
      UUID authorId, UUID weatherId, String content, List<ClothesSnapshot> clothes) {
    if (clothes == null || clothes.isEmpty()) {
      throw new IllegalArgumentException("피드에는 의상이 1벌 이상 필요합니다.");
    }
    Feed feed = new Feed(authorId, weatherId, content);
    feed.clothes.addAll(clothes);
    return feed;
  }
}
