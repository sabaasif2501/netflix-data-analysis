package fi.tuni.softwareex_1;

import java.io.IOException;

public class App {
    public static void main(String[] args) {
        ApiClient apiClient = new ApiClient();

        try {
            // Fetch post with ID 1
            Post post = apiClient.getPost(1);
            System.out.println(post);
        } catch (IOException e) {
            System.err.println("Error fetching data from API: " + e.getMessage());
        }
    }
}
