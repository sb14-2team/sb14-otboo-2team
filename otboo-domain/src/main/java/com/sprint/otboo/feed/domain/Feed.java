package com.sprint.otboo.feed.domain;

import com.sprint.otboo.common.BaseUpdatableEntity;
import com.sprint.otboo.feed.domain.vo.AuthorId;
import com.sprint.otboo.feed.domain.vo.CommentCount;
import com.sprint.otboo.feed.domain.vo.LikeCount;
import com.sprint.otboo.feed.domain.vo.WeatherId;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "feeds")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Feed extends BaseUpdatableEntity {

  @Column(name = "author_id", nullable = false, updatable = false)
  private AuthorId authorId;

  @Column(name = "weather_id", nullable = false, updatable = false)
  private WeatherId weatherId;

  @Column(name = "content", columnDefinition = "text")
  private String content;

  private LikeCount likeCount;

  private CommentCount commentCount;

  @ElementCollection
  @CollectionTable(name = "feed_clothes", joinColumns = @JoinColumn(name = "feed_id"))
  private List<ClothesSnapshot> clothes = new ArrayList<>();

  private Feed(AuthorId authorId, WeatherId weatherId, String content) {
    this.authorId = Objects.requireNonNull(authorId, "작성자는 필수입니다.");
    this.weatherId = Objects.requireNonNull(weatherId, "날씨는 필수입니다.");
    this.content = content;
    this.likeCount = LikeCount.zero();
    this.commentCount = CommentCount.zero();
  }

  public static Feed create(
      AuthorId authorId, WeatherId weatherId, String content, List<ClothesSnapshot> clothes) {
    if (clothes == null || clothes.isEmpty()) {
      throw new IllegalArgumentException("피드에는 의상이 1벌 이상 필요합니다.");
    }
    Feed feed = new Feed(authorId, weatherId, content);
    feed.clothes.addAll(clothes);
    return feed;
  }

  public List<ClothesSnapshot> getClothes() {
    return Collections.unmodifiableList(clothes);
  }
}
