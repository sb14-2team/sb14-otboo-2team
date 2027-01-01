package com.sprint.otboo.user.application;

import com.sprint.otboo.user.domain.Profile;
import com.sprint.otboo.user.domain.ProfileRepository;
import com.sprint.otboo.user.domain.User;
import com.sprint.otboo.user.domain.UserRepository;
import com.sprint.otboo.user.domain.vo.ProfileImageUrl;
import com.sprint.otboo.user.domain.vo.UserId;
import com.sprint.otboo.user.provided.UserReader;
import com.sprint.otboo.user.provided.UserSummary;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class JpaUserReader implements UserReader {

  private final UserRepository userRepository;
  private final ProfileRepository profileRepository;

  @Override
  public Map<UUID, UserSummary> findSummaries(Collection<UUID> userIds) {
    if (userIds.isEmpty()) {
      return Map.of();
    }
    List<UserId> ids = userIds.stream().map(UserId::of).toList();
    Map<UserId, Profile> profiles =
        profileRepository.findAllByUserIdIn(ids).stream()
            .collect(Collectors.toMap(Profile::getUserId, Function.identity()));

    return userRepository.findAllById(userIds).stream()
        .map(user -> toSummary(user, profiles.get(UserId.of(user.getId()))))
        .collect(Collectors.toUnmodifiableMap(UserSummary::userId, Function.identity()));
  }

  @Override
  public List<UUID> findAllIds() {
    return userRepository.findAllIds();
  }

  private UserSummary toSummary(User user, Profile profile) {
    ProfileImageUrl imageUrl = profile == null ? null : profile.getProfileImageUrl();
    return new UserSummary(
        user.getId(), user.getName().value(), imageUrl == null ? null : imageUrl.value());
  }
}
