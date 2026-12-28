package com.sprint.otboo.clothes.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.clothes.domain.exception.InvalidAttributeDefinitionNameException;
import com.sprint.otboo.clothes.domain.exception.InvalidAttributeOptionValueException;
import com.sprint.otboo.clothes.domain.exception.InvalidClothesImageUrlException;
import com.sprint.otboo.clothes.domain.exception.InvalidClothesNameException;
import com.sprint.otboo.clothes.domain.vo.AttributeDefinitionName;
import com.sprint.otboo.clothes.domain.vo.AttributeOptionValue;
import com.sprint.otboo.clothes.domain.vo.ClothesImageUrl;
import com.sprint.otboo.clothes.domain.vo.ClothesName;
import com.sprint.otboo.config.JpaAuditingConfig;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import(JpaAuditingConfig.class)
class ClothesValuePersistenceTest {

  @PersistenceContext private EntityManager em;

  @ParameterizedTest
  @NullAndEmptySource
  @ValueSource(strings = {" ", "\t\n"})
  void 의상과_속성의_빈_문자열은_생성_시_거부한다(String blank) {
    UUID ownerId = UUID.randomUUID();
    ClothesImageUrl imageUrl = ClothesImageUrl.from("https://example.com/coat.png");
    AttributeDefinition definition = AttributeDefinition.create("색상");

    assertThatThrownBy(() -> Clothes.create(ownerId, blank, ClothesType.OUTER))
        .isInstanceOf(InvalidClothesNameException.class);
    assertThatThrownBy(() -> Clothes.createWithImage(ownerId, blank, ClothesType.OUTER, imageUrl))
        .isInstanceOf(InvalidClothesNameException.class);
    assertThatThrownBy(() -> AttributeDefinition.create(blank))
        .isInstanceOf(InvalidAttributeDefinitionNameException.class);
    assertThatThrownBy(() -> AttributeOption.create(definition, blank))
        .isInstanceOf(InvalidAttributeOptionValueException.class);
    assertThatThrownBy(() -> new ClothesImageUrl(blank))
        .isInstanceOf(InvalidClothesImageUrlException.class);
  }

  @Test
  void 값_객체를_기존_문자열_컬럼에_저장하고_복원한다() {
    Clothes clothes =
        Clothes.createWithImage(
            UUID.randomUUID(),
            "겨울 코트",
            ClothesType.OUTER,
            ClothesImageUrl.from("https://example.com/coat.png"));
    AttributeDefinition definition = AttributeDefinition.create("색상");
    AttributeOption option = AttributeOption.create(definition, "검정");

    em.persist(clothes);
    em.persist(definition);
    em.persist(option);
    em.flush();
    em.clear();

    assertThat(em.createNativeQuery("select name from clothes").getSingleResult())
        .isEqualTo("겨울 코트");
    assertThat(em.createNativeQuery("select name from attribute_defs").getSingleResult())
        .isEqualTo("색상");
    assertThat(em.createNativeQuery("select option_value from attribute_options").getSingleResult())
        .isEqualTo("검정");

    Clothes found = em.find(Clothes.class, clothes.getId());
    assertThat(found.getName()).isEqualTo(ClothesName.from("겨울 코트"));
    assertThat(found.getImageUrl()).isEqualTo(ClothesImageUrl.from("https://example.com/coat.png"));
    assertThat(
            em.createQuery(
                    "select d.name from AttributeDefinition d", AttributeDefinitionName.class)
                .getSingleResult())
        .isEqualTo(AttributeDefinitionName.from("색상"));
    assertThat(
            em.createQuery("select o.value from AttributeOption o", AttributeOptionValue.class)
                .getSingleResult())
        .isEqualTo(AttributeOptionValue.from("검정"));
  }
}
