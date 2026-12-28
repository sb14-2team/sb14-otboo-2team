package com.sprint.otboo.clothes.domain;

import com.sprint.otboo.clothes.domain.vo.AttributeDefinitionName;
import com.sprint.otboo.clothes.persistence.AttributeDefinitionNameConverter;
import com.sprint.otboo.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "attribute_defs")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AttributeDefinition extends BaseEntity {

    @Column(nullable = false)
    @Convert(converter = AttributeDefinitionNameConverter.class)
    private AttributeDefinitionName name;

    public static AttributeDefinition create(String name) {
        AttributeDefinition definition = new AttributeDefinition();
        definition.name = AttributeDefinitionName.from(name);
        return definition;
    }
}
