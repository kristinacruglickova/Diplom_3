package stellarburgers.ui.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import stellarburgers.ui.model.UserCredentials;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserApiHelper {

    private static final String BASE_URI = "https://stellarburgers.education-services.ru";
    private static final Pattern ACCESS_TOKEN_PATTERN = Pattern.compile("\"accessToken\"\\s*:\\s*\"([^\"]+)\"");

    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Step("Создать пользователя через API")
    public String createUser(UserCredentials user) {
        String body = serialize(user);
        return sendAndExtractToken("/api/auth/register", "POST", body, null);
    }

    @Step("Выполнить логин пользователя через API")
    public String login(UserCredentials user) {
        String body = serialize(Map.of(
                "email", user.getEmail(),
                "password", user.getPassword()
        ));
        return sendAndExtractToken("/api/auth/login", "POST", body, null);
    }

    @Step("Удалить пользователя через API")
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

    private String serialize(Object payload) {
        try {
            return objectMapper.writeValueAsString(payload);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Не удалось сериализовать тело запроса", exception);
        }
    }
}
