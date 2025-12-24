package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.function.Supplier;

public class ShippingPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ShippingPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectYape (){
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Yape\"]")
        )).click();
    }

    public void confirmPurchase(){
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Confirmar Compra\"]")
        )).click();
    }

    public boolean isPurchaseSuccessMessageDisplayed(){
        try{
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[@text=\"¡Pedido Confirmado!\"]")
            )).isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public boolean isAddressRequiredMessageDisplayed(){
        try{
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath("(//android.widget.TextView[@text=\"La dirección es requerida\"])[1]")
            )).isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    private WebElement getAddressField() {
        return driver.findElement(
                AppiumBy.xpath(
                        "//android.widget.EditText[@text=\"Av. Principal 123\"]"
                )
        );
    }

    public void clearAddressField() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement address = wait.until(ExpectedConditions.elementToBeClickable(getAddressField()));
        address.clear(); // Limpia el texto existente
    }


}
