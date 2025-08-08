package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class MethodHandles {

    protected WebDriver driver;

    WebDriverWait wait;

    public MethodHandles(WebDriver driver){
        this.driver = driver;
    }

    public WebElement webElement(By locator){
        return driver.findElement(locator);
    }

//    protected void explicitWait(By locator, int time){
//        wait = new WebDriverWait(driver, Duration.ofSeconds(time));
//        wait.until(ExpectedConditions.and(
//                ExpectedConditions.visibilityOf(webElement(locator)),
//                ExpectedConditions.presenceOfElementLocated(locator),
//                ExpectedConditions.elementToBeClickable(webElement(locator)),
//                ExpectedConditions.visibilityOfElementLocated(locator)));
//    }

    public WebElement explicitWait(By locator, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement explicitWait(WebElement parent, By locator, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(driver -> {
                    WebElement element = parent.findElement(locator);
                    return element.isDisplayed() ? element : null;
                });
    }

    // Fluent wait for element to be visible
    protected WebElement waitForElementVisible(By locator, int time){
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(time))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator, int time){
        explicitWait(locator, time);
        webElement(locator).click();
    }

    protected void sendKeys(By locator, int time, String text){
        explicitWait(locator, time);
        webElement(locator).sendKeys(text);
    }

    protected String getText(By locator, int time){
        explicitWait(locator, time);
        return webElement(locator).getText();
    }

    protected List<WebElement> findElements(By locator, int time) {
        explicitWait(locator, time);
        return driver.findElements(locator);
    }


}