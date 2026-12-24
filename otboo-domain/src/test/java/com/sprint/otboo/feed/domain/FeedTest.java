package com.sprint.otboo.feed.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.feed.domain.vo.AuthorId;
import com.sprint.otboo.feed.domain.vo.WeatherId;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FeedTest {

  private final AuthorId authorId = AuthorId.of(UUID.randomUUID());
  private final WeatherId weatherId = WeatherId.of(UUID.randomUUID());

  @Test
  void 의상을_포함해_피드를_만들_수_있다() {
    ClothesSnapshot padding = snapshot("패딩");
    ClothesSnapshot jeans = snapshot("청바지");

    Feed feed = Feed.create(authorId, weatherId, "오늘 추움", List.of(padding, jeans));

    assertThat(feed.getAuthorId()).isEqualTo(authorId);
    assertThat(feed.getWeatherId()).isEqualTo(weatherId);
    assertThat(feed.getContent()).isEqualTo("오늘 추움");
    assertThat(feed.getClothes()).containsExactly(padding, jeans);
    assertThat(feed.getLikeCount().value()).isZero();
    assertThat(feed.getCommentCount().value()).isZero();
  }

  @Test
  void 의상이_없으면_피드를_만들_수_없다() {
    assertThatThrownBy(() -> Feed.create(authorId, weatherId, "내용", List.of()))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void 의상_목록이_null이면_피드를_만들_수_없다() {
    assertThatThrownBy(() -> Feed.create(authorId, weatherId, "내용", null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void 피드_밖에서_의상을_지울_수_없다() {
    Feed feed = Feed.create(authorId, weatherId, "내용", List.of(snapshot("패딩")));

    assertThatThrownBy(() -> feed.getClothes().clear())
        .isInstanceOf(UnsupportedOperationException.class);
  }

  private ClothesSnapshot snapshot(String name) {
    return new ClothesSnapshot(UUID.randomUUID(), name, null, ClothesCategory.OUTER, List.of());
  }
}
