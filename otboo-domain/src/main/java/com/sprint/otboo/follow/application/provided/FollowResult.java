package com.sprint.otboo.follow.application.provided;

import java.util.UUID;

public record FollowResult(UUID followId, UUID followerId, UUID followeeId) {}
