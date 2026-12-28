package com.sprint.otboo.clothes.domain;

import com.sprint.otboo.clothes.domain.vo.AttributeOptionValue;
import com.sprint.otboo.clothes.persistence.AttributeOptionValueConverter;
import com.sprint.otboo.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "attribute_options",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"definition_id", "option_value"})})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AttributeOption extends BaseEntity {

    @Column(name = "option_value", nullable = false)
    @Convert(converter = AttributeOptionValueConverter.class)
    private AttributeOptionValue value;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "definition_id", nullable = false)
    private AttributeDefinition definition;

    public static AttributeOption create(AttributeDefinition definition, String value) {
        AttributeOption option = new AttributeOption();
        option.definition = definition;
        option.value = AttributeOptionValue.from(value);
        return option;
    }
}
