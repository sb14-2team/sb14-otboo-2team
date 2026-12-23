package com.sprint.otboo.feed.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FeedTest {

  @Test
  void 의상을_포함해_피드를_만들_수_있다() {
    // given
    UUID authorId = UUID.randomUUID();
    UUID weatherId = UUID.randomUUID();
    ClothesSnapshot padding = snapshot("패딩");
    ClothesSnapshot jeans = snapshot("청바지");

    // when
    Feed feed = Feed.create(authorId, weatherId, "오늘 추움", List.of(padding, jeans));

    // then
    assertThat(feed.getAuthorId()).isEqualTo(authorId);
    assertThat(feed.getWeatherId()).isEqualTo(weatherId);
    assertThat(feed.getContent()).isEqualTo("오늘 추움");
    assertThat(feed.getClothes()).containsExactly(padding, jeans);
    assertThat(feed.getLikeCount()).isZero();
    assertThat(feed.getCommentCount()).isZero();
  }

  @Test
  void 의상이_없으면_피드를_만들_수_없다() {
    assertThatThrownBy(() -> Feed.create(UUID.randomUUID(), UUID.randomUUID(), "내용", List.of()))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void 의상_목록이_null이면_피드를_만들_수_없다() {
    assertThatThrownBy(() -> Feed.create(UUID.randomUUID(), UUID.randomUUID(), "내용", null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  private ClothesSnapshot snapshot(String name) {
    return new ClothesSnapshot(UUID.randomUUID(), name, null, ClothesCategory.OUTER, List.of());
  }
}
