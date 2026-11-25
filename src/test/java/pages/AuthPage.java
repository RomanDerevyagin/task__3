package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AuthPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By email = By.xpath("//label[text()='Email']/following-sibling::input");
    private By password = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private By name = By.xpath("//label[text()='Имя']/following-sibling::input");
    private By loginButton = By.className("button_button__33qZ0");
    private By registrButton = By.className("Auth_link__1fOlj");
    private By registrButton1 = By.xpath("//button[text()='Зарегистрироваться']");
    private By loginButton1 = By.className("Auth_link__1fOlj");
    private By resetButton = By.xpath("//a[text()='Восстановить пароль']");
    private By enter = By.xpath("//*[contains(text(),'Вход')]");
    private By exitButton = By.xpath("//button[text()='Выход']");

    public AuthPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Клик по ссылке 'Зарегистрироваться'")
    public void clickRegistrButton(){
        wait.until(ExpectedConditions.elementToBeClickable(registrButton)).click();
    }

    @Step("Клик по ссылке 'Войти'")
    public void clickLoginButton(){
        wait.until(ExpectedConditions.elementToBeClickable(loginButton1)).click();
    }

    @Step("Клик по ссылке 'Восстановить пароль'")
    public void clickResetButton(){
        wait.until(ExpectedConditions.elementToBeClickable(resetButton)).click();
    }

    public String getEnterText() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(enter)).getText();
    }

    public String pas() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[text()='Некорректный пароль']")
        )).getText();
    }

    @Step("Клик по кнопке 'Выход'")
    public void clickExitButton(){
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(exitButton));
        btn.sendKeys(Keys.ENTER);
    }

    @Step("Авторизация пользователя")
    public void logAuth(String email1, String password1){
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(email1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(password1);
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
    }

    @Step("Регистрация пользователя")
    public void registrAuth(String name1, String email1, String password1){
        wait.until(ExpectedConditions.visibilityOfElementLocated(name)).sendKeys(name1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(email1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(password1);
        wait.until(ExpectedConditions.elementToBeClickable(registrButton1)).click();
    }
}