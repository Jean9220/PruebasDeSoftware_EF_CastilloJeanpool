package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class ProfilePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ProfilePage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLogout(){
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.view.View[@content-desc=\"Cerrar sesión\"]")
        )).click();
    }

    public void confirmaLogout(){
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Sí, cerrar sesión\"]")
        )).click();
    }

    public String getCurrentUsername(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("username")
        )).getText();
    }
}
