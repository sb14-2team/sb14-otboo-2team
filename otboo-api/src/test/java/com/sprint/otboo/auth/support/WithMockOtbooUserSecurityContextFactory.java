package com.sprint.otboo.auth.support;

import com.sprint.otboo.auth.provided.AuthUser;
import java.util.UUID;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.test.context.support.WithSecurityContextFactory;

class WithMockOtbooUserSecurityContextFactory
    implements WithSecurityContextFactory<WithMockOtbooUser> {

  @Override
  public SecurityContext createSecurityContext(WithMockOtbooUser annotation) {
    SecurityContext context = SecurityContextHolder.createEmptyContext();
    context.setAuthentication(
        UsernamePasswordAuthenticationToken.authenticated(
            new AuthUser(UUID.fromString(annotation.userId())),
            null,
            AuthorityUtils.createAuthorityList("ROLE_" + annotation.role())));
    return context;
  }
}
