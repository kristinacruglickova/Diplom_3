package stellarburgers.ui;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import stellarburgers.ui.model.UserCredentials;
import stellarburgers.ui.util.UserApiHelper;
import stellarburgers.ui.util.UserGenerator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseUiTest {

    private final UserApiHelper userApiHelper = new UserApiHelper();
    private UserCredentials createdUser;
    private String accessToken;

    @After
    public void cleanupUser() {
        if (accessToken == null && createdUser != null) {
            accessToken = userApiHelper.login(createdUser);
        }

        userApiHelper.deleteUser(accessToken);
    }

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Проверка успешной регистрации пользователя с валидными данными.")
    public void successfulRegistration() {
        createdUser = UserGenerator.createRandomUser();

        registerPage.open();
        registerPage.register(createdUser);

        loginPage.waitForUrlContains("/login");
        assertTrue(loginPage.isLoginButtonVisible());
    }

    @Test
    @DisplayName("Ошибка регистрации при коротком пароле")
    @Description("Проверка отображения ошибки при вводе пароля короче шести символов.")
    public void invalidPasswordShowsError() {
        UserCredentials user = new UserCredentials("ShortPass", UserGenerator.createRandomUser().getEmail(), "12345");

        registerPage.open();
        registerPage.register(user);

        assertEquals("Некорректный пароль", registerPage.getInvalidPasswordMessage());
    }
}
