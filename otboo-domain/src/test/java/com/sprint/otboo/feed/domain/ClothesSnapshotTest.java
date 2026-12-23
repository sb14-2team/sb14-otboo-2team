package com.sprint.otboo.feed.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class ClothesSnapshotTest {

  @Test
  void 속성이_null이면_빈_목록으로_만든다() {
    ClothesSnapshot snapshot =
        new ClothesSnapshot(UUID.randomUUID(), "반팔", null, ClothesCategory.TOP, null);

    assertThat(snapshot.attributes()).isEmpty();
  }

  @Test
  void 넘겨준_속성_목록이_나중에_바뀌어도_스냅샷은_바뀌지_않는다() {
    // given
    List<AttributeSnapshot> attributes = new ArrayList<>();
    attributes.add(new AttributeSnapshot(UUID.randomUUID(), "두께", List.of(), "얇음"));
    ClothesSnapshot snapshot =
        new ClothesSnapshot(UUID.randomUUID(), "반팔", null, ClothesCategory.TOP, attributes);

    // when
    attributes.clear();

    // then
    assertThat(snapshot.attributes()).hasSize(1);
  }

  @Test
  void 값이_같으면_같은_스냅샷이다() {
    UUID id = UUID.randomUUID();

    ClothesSnapshot a = new ClothesSnapshot(id, "패딩", null, ClothesCategory.OUTER, List.of());
    ClothesSnapshot b = new ClothesSnapshot(id, "패딩", null, ClothesCategory.OUTER, List.of());

    assertThat(a).isEqualTo(b);
  }
}
