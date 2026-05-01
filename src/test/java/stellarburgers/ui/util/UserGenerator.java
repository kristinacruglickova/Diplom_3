package stellarburgers.ui.util;

import io.qameta.allure.Step;
import stellarburgers.ui.model.UserCredentials;

import java.util.UUID;

public final class UserGenerator {

    private UserGenerator() {
    }

    @Step("Сгенерировать случайные данные пользователя")
    public static UserCredentials createRandomUser() {
        String value = UUID.randomUUID().toString().replace("-", "");
        return new UserCredentials(
                "User" + value.substring(0, 8),
                "ui-" + value.substring(8, 20) + "@example.com",
                "Password123"
        );
    }
}
