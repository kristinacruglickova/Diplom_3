package stellarburgers.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    public static final String URL = "https://stellarburgers.education-services.ru/";

    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By placeOrderButton = By.xpath("//button[text()='Оформить заказ']");
    private final By bunsTab = By.xpath("//*[contains(@class,'tab_tab__')][.//span[text()='Булки']]");
    private final By saucesTab = By.xpath("//*[contains(@class,'tab_tab__')][.//span[text()='Соусы']]");
    private final By fillingsTab = By.xpath("//*[contains(@class,'tab_tab__')][.//span[text()='Начинки']]");
    private final By currentTab = By.xpath("//*[contains(@class,'tab_tab_type_current')]//span");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(URL);
    }

    @Step("Открыть форму входа с главной страницы")
    public void clickLoginButton() {
        click(loginButton);
    }

    @Step("Открыть личный кабинет")
    public void clickPersonalAccountButton() {
        click(personalAccountButton);
    }

    @Step("Открыть вкладку 'Соусы'")
    public void clickSaucesTab() {
        openTab(saucesTab, "Соусы");
    }

    @Step("Открыть вкладку 'Начинки'")
    public void clickFillingsTab() {
        openTab(fillingsTab, "Начинки");
    }

    @Step("Открыть вкладку 'Булки'")
    public void clickBunsTab() {
        openTab(bunsTab, "Булки");
    }

    @Step("Проверить видимость кнопки 'Оформить заказ'")
    public boolean isPlaceOrderButtonVisible() {
        return isVisible(placeOrderButton);
    }

    @Step("Получить текст активной вкладки конструктора")
    public String getCurrentTabText() {
        return getText(currentTab);
    }

    private void openTab(By tabLocator, String expectedTabText) {
        scrollIntoView(tabLocator);
        click(tabLocator);

        if (!expectedTabText.equals(getCurrentTabText())) {
            clickWithJavaScript(tabLocator);
        }

        waitForText(currentTab, expectedTabText);
    }
}
