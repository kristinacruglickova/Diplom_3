package stellarburgers.ui.util;

import stellarburgers.ui.model.UserCredentials;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserApiHelper {

    private static final String BASE_URI = "https://stellarburgers.education-services.ru";
    private static final Pattern ACCESS_TOKEN_PATTERN = Pattern.compile("\"accessToken\"\\s*:\\s*\"([^\"]+)\"");

    private final HttpClient client = HttpClient.newHttpClient();

    public String createUser(UserCredentials user) {
        String body = "{"
                + "\"email\":\"" + escape(user.getEmail()) + "\","
                + "\"password\":\"" + escape(user.getPassword()) + "\","
                + "\"name\":\"" + escape(user.getName()) + "\""
                + "}";

        return sendAndExtractToken("/api/auth/register", "POST", body, null);
    }

    public String login(UserCredentials user) {
        String body = "{"
                + "\"email\":\"" + escape(user.getEmail()) + "\","
                + "\"password\":\"" + escape(user.getPassword()) + "\""
                + "}";

        return sendAndExtractToken("/api/auth/login", "POST", body, null);
    }

    public void deleteUser(String accessToken) {
        if (accessToken == null) {
            return;
        }

        send("/api/auth/user", "DELETE", null, accessToken);
    }

    private String sendAndExtractToken(String path, String method, String body, String accessToken) {
        String responseBody = send(path, method, body, accessToken);
        Matcher matcher = ACCESS_TOKEN_PATTERN.matcher(responseBody);
        return matcher.find() ? matcher.group(1) : null;
    }

    private String send(String path, String method, String body, String accessToken) {
        try {
            HttpRequest.Builder requestBuilder = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URI + path))
                    .header("Content-Type", "application/json; charset=UTF-8");

            if (accessToken != null) {
                requestBuilder.header("Authorization", accessToken);
            }

            if ("DELETE".equals(method)) {
                requestBuilder.DELETE();
            } else {
                requestBuilder.method(method, HttpRequest.BodyPublishers.ofString(body == null ? "" : body, StandardCharsets.UTF_8));
            }

            HttpResponse<String> response = client.send(requestBuilder.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            return response.body();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Не удалось выполнить запрос к API Stellar Burgers", exception);
        } catch (IOException exception) {
            throw new IllegalStateException("Не удалось выполнить запрос к API Stellar Burgers", exception);
        }
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
