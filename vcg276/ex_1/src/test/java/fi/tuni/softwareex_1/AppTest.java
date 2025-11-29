package fi.tuni.softwareex_1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.google.gson.Gson;

public class AppTest {

    @Test
    void testJsonParsing() {
        // Sample JSON representing a post
        String sample = "{\"userId\":1,\"id\":1,\"title\":\"Hello\",\"body\":\"Test\"}";

        // Parse JSON into Post object
        Gson gson = new Gson();
        Post post = gson.fromJson(sample, Post.class);

        // Assertions to verify parsing works correctly
        assertEquals(1, post.getId(), "Post ID should be 1");
        assertEquals("Hello", post.getTitle(), "Post title should match");
        assertEquals("Test", post.getBody(), "Post body should match");
        assertEquals(1, post.getUserId(), "User ID should match");
    }
}
