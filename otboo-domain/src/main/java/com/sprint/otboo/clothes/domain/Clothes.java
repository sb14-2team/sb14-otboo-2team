package com.sprint.otboo.clothes.domain;

import com.sprint.otboo.clothes.domain.exception.InvalidClothesImageUrlException;
import com.sprint.otboo.clothes.domain.vo.ClothesImageUrl;
import com.sprint.otboo.clothes.domain.vo.ClothesName;
import com.sprint.otboo.clothes.persistence.ClothesImageUrlConverter;
import com.sprint.otboo.clothes.persistence.ClothesNameConverter;
import com.sprint.otboo.common.BaseUpdatableEntity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "clothes")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Clothes extends BaseUpdatableEntity {

    @Column(nullable = false, updatable = false)
    private UUID ownerId;

    @Column(nullable = false)
    @Convert(converter = ClothesNameConverter.class)
    private ClothesName name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClothesType type;

    @Column(nullable = false)
    @Convert(converter = ClothesImageUrlConverter.class)
    private ClothesImageUrl imageUrl;

    @OneToMany(
            mappedBy = "clothes",
            fetch = FetchType.LAZY,
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE},
            orphanRemoval = true)
    private List<ClothesAttribute> attributes = new ArrayList<>();

    public static Clothes create(UUID ownerId, String name, ClothesType type) {
        Clothes creating = new Clothes();
        creating.ownerId = ownerId;
        creating.name = ClothesName.from(name);
        creating.type = type;
        return creating;
    }

    public static Clothes createWithImage(
            UUID ownerId, String name, ClothesType type, ClothesImageUrl imageUrl) {
        if (imageUrl == null) {
            throw InvalidClothesImageUrlException.blank(null);
        }
        Clothes creating = create(ownerId, name, type);
        creating.imageUrl = imageUrl;
        return creating;
    }
}
