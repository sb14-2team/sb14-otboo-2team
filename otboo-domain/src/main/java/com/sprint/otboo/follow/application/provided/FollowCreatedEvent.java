package com.sprint.otboo.follow.application.provided;

import java.util.UUID;

public record FollowCreatedEvent(UUID followId, UUID followerId, UUID followeeId) {}
