package stellarburgers.ui.util;

import stellarburgers.ui.model.UserCredentials;

import java.util.UUID;

public final class UserGenerator {

    private UserGenerator() {
    }

    public static UserCredentials createRandomUser() {
        String value = UUID.randomUUID().toString().replace("-", "");
        return new UserCredentials(
                "User" + value.substring(0, 8),
                "ui-" + value.substring(8, 20) + "@example.com",
                "Password123"
        );
    }
}
