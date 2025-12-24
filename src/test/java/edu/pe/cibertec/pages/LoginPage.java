package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private AndroidDriver driver;

    private By homeTitle = AppiumBy.xpath("//android.widget.TextView[@text='Productos']");
    private By errorMessage = AppiumBy.androidUIAutomator("new UiSelector().text(\"Contraseña incorrecta\")");
    private By errorMessageEmail = AppiumBy.androidUIAutomator("new UiSelector().text(\"Email no registrado\")");

    public LoginPage(AndroidDriver driver){
        this.driver = driver;
    }
    // LOCALIZADORES DE PANTALLA
    private WebElement getEmailField(){
        return  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                )
        );
    }

    private WebElement getPasswordField(){
        return  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                )
        );
    }

    private WebElement getLoginButton(){
        return  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.Button\").instance(1)"
                )
        );
    }


    // ACCIONES DE LOS ELEMENTOS

    public void enterEmail(String email){
        getEmailField().click();
        getEmailField().clear();
        getEmailField().sendKeys(email);
        driver.hideKeyboard();
    }

    public void enterPassword(String password)
    {
        getPasswordField().click();
        getPasswordField().clear();
        getPasswordField().sendKeys(password);
        driver.hideKeyboard();
    }

    public void clickLoginButton (){
        getLoginButton().click();
    }

    public void login(String email, String password){
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public boolean isHomeDisplayed() {
        return driver.findElement(homeTitle).isDisplayed();
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElement(errorMessage).isDisplayed();
    }

    public boolean isErrorMessageEmailDisplayed() {
        return driver.findElement(errorMessageEmail).isDisplayed();
    }

    public boolean isLoginDisplayed() {
        try {
            return getEmailField().isDisplayed() && getLoginButton().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}

