package stellarburgers.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import stellarburgers.ui.model.UserCredentials;

public class LoginPage extends BasePage {

    public static final String URL = "https://stellarburgers.education-services.ru/login";

    private final By emailInput = By.name("name");
    private final By passwordInput = By.name("Пароль");
    private final By submitButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу входа")
    public void open() {
        driver.get(URL);
    }

    @Step("Авторизоваться пользователем")
    public void login(UserCredentials user) {
        type(emailInput, user.getEmail());
        type(passwordInput, user.getPassword());
        click(submitButton);
    }

    @Step("Перейти к форме регистрации")
    public void clickRegisterLink() {
        click(registerLink);
    }

    @Step("Перейти к форме восстановления пароля")
    public void clickForgotPasswordLink() {
        click(forgotPasswordLink);
    }

    @Step("Проверить видимость кнопки 'Войти'")
    public boolean isLoginButtonVisible() {
        return isVisible(submitButton);
    }
}
