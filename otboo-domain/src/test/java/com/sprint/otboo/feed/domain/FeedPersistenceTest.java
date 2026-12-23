package com.sprint.otboo.feed.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.sprint.otboo.config.JpaAuditingConfig;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import(JpaAuditingConfig.class)
class FeedPersistenceTest {

    @PersistenceContext private EntityManager em;

    @Test
    void 피드를_저장하면_의상_스냅샷과_속성_JSON도_함께_저장된다() {
        // given
        AttributeSnapshot thickness =
            new AttributeSnapshot(UUID.randomUUID(), "두께", List.of("얇음", "두꺼움"), "두꺼움");
        FeedClothes padding =
            FeedClothes.snapshot(UUID.randomUUID(), "패딩", null, "OUTER", List.of(thickness));
        Feed feed = Feed.create(UUID.randomUUID(), UUID.randomUUID(), "내용", List.of(padding));

        // when
        em.persist(feed);   // FeedClothes는 따로 persist 안 함 → cascade 확인
        em.flush();
        em.clear();         // 영속성 컨텍스트 비우기 → 진짜 DB에서 다시 읽게

        Feed found = em.find(Feed.class, feed.getId());

        // then
        assertThat(found.getClothes()).hasSize(1);
        FeedClothes foundClothes = found.getClothes().getFirst();
        assertThat(foundClothes.getName()).isEqualTo("패딩");
        assertThat(foundClothes.getAttributes()).containsExactly(thickness);
    }
}