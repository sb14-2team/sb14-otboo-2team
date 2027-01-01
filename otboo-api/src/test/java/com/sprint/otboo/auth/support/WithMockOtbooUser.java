package com.sprint.otboo.auth.support;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.security.test.context.support.WithSecurityContext;

/** 로그인한 사용자로 테스트를 실행한다. 어드민은 {@code @WithMockOtbooUser(role = "ADMIN")}. */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@WithSecurityContext(factory = WithMockOtbooUserSecurityContextFactory.class)
public @interface WithMockOtbooUser {

  String DEFAULT_USER_ID = "00000000-0000-7000-8000-000000000001";

  String userId() default DEFAULT_USER_ID;

  String role() default "USER";
}
