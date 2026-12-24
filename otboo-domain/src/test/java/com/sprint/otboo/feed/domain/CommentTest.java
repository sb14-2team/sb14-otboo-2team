package com.sprint.otboo.feed.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.feed.domain.vo.AuthorId;
import com.sprint.otboo.feed.domain.vo.CommentContent;
import com.sprint.otboo.feed.domain.vo.FeedId;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CommentTest {

  @Test
  void 댓글을_작성할_수_있다() {
    FeedId feedId = FeedId.of(UUID.randomUUID());
    AuthorId authorId = AuthorId.of(UUID.randomUUID());
    CommentContent content = CommentContent.of("멋져요");

    Comment comment = Comment.create(feedId, authorId, content);

    assertThat(comment.getFeedId()).isEqualTo(feedId);
    assertThat(comment.getAuthorId()).isEqualTo(authorId);
    assertThat(comment.getContent()).isEqualTo(content);
  }

  @ParameterizedTest
  @NullAndEmptySource
  @ValueSource(strings = {"   ", "\t", "\n"})
  void 내용이_비어있으면_댓글_내용을_만들_수_없다(String value) {
    assertThatThrownBy(() -> CommentContent.of(value)).isInstanceOf(IllegalArgumentException.class);
  }
}
