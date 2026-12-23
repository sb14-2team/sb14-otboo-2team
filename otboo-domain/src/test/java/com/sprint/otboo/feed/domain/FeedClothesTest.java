package com.sprint.otboo.feed.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FeedClothesTest {

    @Test
    void 등록_시점의_의상_정보를_그대로_복사한다() {
        // given
        UUID clothesId = UUID.randomUUID();
        AttributeSnapshot thickness =
            new AttributeSnapshot(UUID.randomUUID(), "두께", List.of("얇음", "두꺼움"), "두꺼움");

        // when
        FeedClothes snapshot =
            FeedClothes.snapshot(clothesId, "검정 패딩", "/img/a.jpg", "OUTER", List.of(thickness));

        // then
        assertThat(snapshot.getClothesId()).isEqualTo(clothesId);
        assertThat(snapshot.getName()).isEqualTo("검정 패딩");
        assertThat(snapshot.getImageUrl()).isEqualTo("/img/a.jpg");
        assertThat(snapshot.getType()).isEqualTo("OUTER");
        assertThat(snapshot.getAttributes()).containsExactly(thickness);
    }

    @Test
    void 속성이_null이면_빈_목록으로_저장한다() {
        FeedClothes snapshot =
            FeedClothes.snapshot(UUID.randomUUID(), "반팔", null, "TOP", null);

        assertThat(snapshot.getAttributes()).isEmpty();
    }

    @Test
    void 넘겨준_속성_목록이_나중에_바뀌어도_스냅샷은_바뀌지_않는다() {
        // given
        List<AttributeSnapshot> attributes = new ArrayList<>();
        attributes.add(new AttributeSnapshot(UUID.randomUUID(), "두께", List.of(), "얇음"));
        FeedClothes snapshot =
            FeedClothes.snapshot(UUID.randomUUID(), "반팔", null, "TOP", attributes);

        // when
        attributes.clear();

        // then
        assertThat(snapshot.getAttributes()).hasSize(1);
    }
}