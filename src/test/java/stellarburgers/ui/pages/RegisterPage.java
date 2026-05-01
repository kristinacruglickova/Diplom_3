package stellarburgers.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import stellarburgers.ui.model.UserCredentials;

public class RegisterPage extends BasePage {

    public static final String URL = "https://stellarburgers.education-services.ru/register";

    private final By nameInput = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By submitButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath("//a[text()='Войти']");
    private final By invalidPasswordMessage = By.xpath("//*[text()='Некорректный пароль']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу регистрации")
    public void open() {
        driver.get(URL);
    }

    @Step("Зарегистрировать нового пользователя")
    public void register(UserCredentials user) {
        type(nameInput, user.getName());
        type(emailInput, user.getEmail());
        type(passwordInput, user.getPassword());
        click(submitButton);
    }

    @Step("Открыть форму входа со страницы регистрации")
    public void clickLoginLink() {
        click(loginLink);
    }

    @Step("Получить текст ошибки некорректного пароля")
    public String getInvalidPasswordMessage() {
        return getText(invalidPasswordMessage);
    }
}
