package org.example.dao;

import org.example.models.Comment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommentDaoTest {

    CommentDao dao = new CommentDao();

    @Test
    void testAddComment() {

        Comment c = new Comment();
        c.setPostId(1);
        c.setUserId(1);
        c.setContent("JUnit test comment");

        assertTrue(dao.addComment(c));
    }
}
