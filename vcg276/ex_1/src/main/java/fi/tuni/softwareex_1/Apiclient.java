package fi.tuni.softwareex_1;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.EntityUtils;

import com.google.gson.Gson;

import java.io.IOException;

public class ApiClient {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/posts/";

    public Post getPost(int id) throws IOException {
        String url = BASE_URL + id;

        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            String json = client.execute(request, response -> EntityUtils.toString(response.getEntity()));

            // Parse JSON into Post object
            Gson gson = new Gson();
            return gson.fromJson(json, Post.class);
        }
    }
}
