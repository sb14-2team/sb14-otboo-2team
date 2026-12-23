package com.sprint.otboo.feed.domain;

import java.util.List;
import java.util.UUID;

public record AttributeSnapshot(
    UUID definitionId, String definitionName, List<String> selectableValues, String value) {}
