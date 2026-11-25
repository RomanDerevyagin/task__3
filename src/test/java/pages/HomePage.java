package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private static final String PROFILE_URL = BASE_URL + "/account/profile";
    private static final String ACTIVE_TAB_CLASS = "tab_tab_type_current";

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    public HomePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    private By mainButtonAuth = By.className("button_button__33qZ0");
    private By orderButton = By.xpath("//button[text()='Оформить заказ']");
    private By personalAccountButton = By.xpath(
            "//p[contains(@class,'AppHeader_header__linkText') and text()='Личный Кабинет']/.."
    );
    private By constructorButton = By.xpath("//p[text()='Конструктор']");
    private By logo = By.className("AppHeader_header__logo__2D0X2");
    private By profile = By.xpath("//a[text()='Профиль']");
    private By mainPageTitle = By.xpath("//h1[text()='Соберите бургер']");

    private By sousTab = By.xpath("//div[contains(@class,'tab_tab') and .//span[text()='Соусы']]");
    private By nachinkiTab = By.xpath("//div[contains(@class,'tab_tab') and .//span[text()='Начинки']]");
    private By bulkiTab = By.xpath("//div[contains(@class,'tab_tab') and .//span[text()='Булки']]");

    @Step("Клик по кнопке 'Войти в аккаунт' на главной")
    public void clickMainButtonAuth(){
        wait.until(ExpectedConditions.elementToBeClickable(mainButtonAuth)).click();
    }

    public String getOrderButtonText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton)).getText();
    }

    public String getMainPageText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mainPageTitle)).getText();
    }

    @Step("Клик по кнопке 'Личный кабинет'")
    public void clickPersonalAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
    }

    @Step("Переход в личный кабинет напрямую по URL")
    public void goToProfileDirectly() {
        driver.get(PROFILE_URL);
    }

    @Step("Клик по кнопке 'Конструктор'")
    public void clickConstructorButton(){
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Клик по логотипу")
    public void clickLogo(){
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    @Step("Клик по вкладке 'Соусы'")
    public void clickSous(){
        clickTab(sousTab);
    }

    @Step("Клик по вкладке 'Начинки'")
    public void clickNachinki(){
        clickTab(nachinkiTab);
    }

    @Step("Клик по вкладке 'Булки'")
    public void clickBulki(){
        clickTab(bulkiTab);
    }

    private void clickTab(By tab) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(tab));
        actions.moveToElement(element).click().perform();
    }

    @Step("Проверка: вкладка 'Соусы' активна")
    public boolean isSousTabActive() {
        return wait.until(ExpectedConditions.attributeContains(
                sousTab, "class", ACTIVE_TAB_CLASS));
    }

    @Step("Проверка: вкладка 'Начинки' активна")
    public boolean isNachinkiTabActive() {
        return wait.until(ExpectedConditions.attributeContains(
                nachinkiTab, "class", ACTIVE_TAB_CLASS));
    }

    @Step("Проверка: вкладка 'Булки' активна")
    public boolean isBulkiTabActive() {
        return wait.until(ExpectedConditions.attributeContains(
                bulkiTab, "class", ACTIVE_TAB_CLASS));
    }
}