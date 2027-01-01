package com.sprint.otboo.user.provided;

import java.util.UUID;

public record UserSummary(UUID userId, String name, String profileImageUrl) {}
