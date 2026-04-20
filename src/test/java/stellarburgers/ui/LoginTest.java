package stellarburgers.ui;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import stellarburgers.ui.model.UserCredentials;
import stellarburgers.ui.util.UserApiHelper;
import stellarburgers.ui.util.UserGenerator;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseUiTest {

    private final UserApiHelper userApiHelper = new UserApiHelper();
    private UserCredentials user;
    private String accessToken;

    @Before
    public void createUser() {
        user = UserGenerator.createRandomUser();
        accessToken = userApiHelper.createUser(user);
    }

    @After
    public void cleanupUser() {
        userApiHelper.deleteUser(accessToken);
    }

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной")
    @Description("Проверка входа пользователя по кнопке входа на главной странице.")
    public void loginFromMainPageButton() {
        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.login(user);

        assertTrue(mainPage.isPlaceOrderButtonVisible());
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    @Description("Проверка входа пользователя через кнопку 'Личный кабинет'.")
    public void loginFromPersonalAccountButton() {
        mainPage.open();
        mainPage.clickPersonalAccountButton();
        loginPage.login(user);

        assertTrue(mainPage.isPlaceOrderButtonVisible());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка входа пользователя через переход на форму входа со страницы регистрации.")
    public void loginFromRegistrationFormButton() {
        registerPage.open();
        registerPage.clickLoginLink();
        loginPage.login(user);

        assertTrue(mainPage.isPlaceOrderButtonVisible());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка входа пользователя через переход на форму входа со страницы восстановления пароля.")
    public void loginFromForgotPasswordFormButton() {
        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();
        loginPage.login(user);

        assertTrue(mainPage.isPlaceOrderButtonVisible());
    }
}
