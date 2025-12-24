package edu.pe.cibertec.pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isCheckoutPageDisplayed(){
        try{
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[@text='Checkout']")
            )).isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public void clickProceedCheckout(){
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Proceder al Pago\"]")
        )).click();
    }

    public boolean isCartEmptyMessageDisplayed(){
        try{
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[@text=\"Tu carrito está vacío\"]")
            )).isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    private WebElement getErrorMessage() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"Tu carrito está vacío\")"
                )
        );
    }

    public boolean isErrorMessageDisplayed() {
        return getErrorMessage().isDisplayed();
    }
}
