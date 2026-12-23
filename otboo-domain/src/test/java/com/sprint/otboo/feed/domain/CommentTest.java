package com.sprint.otboo.feed.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CommentTest {

    @Test
    void 댓글을_작성할_수_있다() {
        UUID feedId = UUID.randomUUID();
        UUID authorId = UUID.randomUUID();

        Comment comment = Comment.create(feedId, authorId, "멋져요");

        assertThat(comment.getFeedId()).isEqualTo(feedId);
        assertThat(comment.getAuthorId()).isEqualTo(authorId);
        assertThat(comment.getContent()).isEqualTo("멋져요");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    void 내용이_비어있으면_댓글을_작성할_수_없다(String content) {
        assertThatThrownBy(() -> Comment.create(UUID.randomUUID(), UUID.randomUUID(), content))
            .isInstanceOf(IllegalArgumentException.class);
    }
}