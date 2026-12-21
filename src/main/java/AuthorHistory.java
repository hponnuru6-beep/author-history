import java.io.IOException;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;  
import java.util.*;
import com.google.gson.*;
public class AuthorHistory {
    static String baseUrl = "https://jsonmock.hackerrank.com/api";
    public static final HttpClient CLIENT = HttpClient.newHttpClient();

    public static void main (String[] args) throws Exception {
        getAuthorHistory(args[0]).forEach(System.out::println);
    }

    private static JsonObject getJson(String path) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + path))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();
        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new IOException("Failed to get data from " + path + ". Status code: " + response.statusCode());
        }
        return JsonParser.parseString(response.body()).getAsJsonObject();
    }

    private static String getText(JsonObject object, String field) {
        JsonElement value = object.get(field);
        return value == null || value.isJsonNull() ? "" : value.getAsString();
    }

    private static List<String> getAuthorHistory(String author) throws IOException, InterruptedException {
        List<String> history = new ArrayList<>();
        String name = URLEncoder.encode(author, StandardCharsets.UTF_8);
        JsonArray users = getJson("/article_users?username=" + name).getAsJsonArray("data");
        if (!users.isEmpty()) {
            String about = getText(users.get(0).getAsJsonObject(), "about");
            if (!about.isEmpty()) {
                history.add(about);
            }
        }

        int page = 1;
        int totalPages;
        do {
            JsonObject response = getJson("/articles?author=" + name + "&page=" + page);
            totalPages = response.get("total_pages").getAsInt();
            
            for (JsonElement element : response.getAsJsonArray("data")) {
                JsonObject article = element.getAsJsonObject();
                String title = getText(article, "title");
                if (title.isEmpty()){
                    title = getText(article, "story_title");
                }
                if (!title.isEmpty()) {
                    history.add(title);
                }
            }
            page++;
        } while (page <= totalPages);
        return history;

    }
}
