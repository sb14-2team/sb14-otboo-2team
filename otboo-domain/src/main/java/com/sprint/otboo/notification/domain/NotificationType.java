package com.sprint.otboo.notification.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum NotificationType {
  FOLLOWED,
  FEED_LIKED,
  FEED_COMMENTED,
  FEED_CREATED,
  DIRECT_MESSAGE_RECEIVED,
  CLOTHES_ATTRIBUTE_CREATED,
  WEATHER_ALERT,
  ROLE_CHANGED
}
