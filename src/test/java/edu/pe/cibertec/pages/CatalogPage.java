package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CatalogPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CatalogPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void searchProduct(String productName){
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.xpath("//android.widget.EditText")
                ));
        searchBox.clear();
        searchBox.sendKeys(productName);
    }

    public boolean areProductsContaining(String text){
        try {
            List<WebElement> products = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,'"+text+"')]")
                    ));
            return products.size() > 0;
        } catch (Exception e){
            return false;
        }
    }

    public void filterByCategory(String category){
        WebElement filter = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.xpath("//android.widget.TextView[@text='"+category+"']")
                ));
        filter.click();
    }

    public boolean areProductsFromCategory(String category){
        try {
            List<WebElement> products = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            AppiumBy.xpath("//android.widget.TextView[@text='"+category+"']")
                    ));
            return products.size() > 0;
        } catch (Exception e){
            return false;
        }
    }
}
