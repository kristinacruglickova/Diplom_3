package stellarburgers.ui;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ConstructorNavigationTest extends BaseUiTest {

    @Test
    @DisplayName("Переход к вкладке 'Соусы'")
    @Description("Проверка перехода в раздел конструктора 'Соусы'.")
    public void switchToSaucesTab() {
        mainPage.open();
        mainPage.clickSaucesTab();

        assertEquals("Соусы", mainPage.getCurrentTabText());
    }

    @Test
    @DisplayName("Переход к вкладке 'Начинки'")
    @Description("Проверка перехода в раздел конструктора 'Начинки'.")
    public void switchToFillingsTab() {
        mainPage.open();
        mainPage.clickFillingsTab();

        assertEquals("Начинки", mainPage.getCurrentTabText());
    }

    @Test
    @DisplayName("Переход обратно к вкладке 'Булки'")
    @Description("Проверка возврата в раздел конструктора 'Булки'.")
    public void switchToBunsTab() {
        mainPage.open();
        mainPage.clickFillingsTab();
        mainPage.clickBunsTab();

        assertEquals("Булки", mainPage.getCurrentTabText());
    }
}
