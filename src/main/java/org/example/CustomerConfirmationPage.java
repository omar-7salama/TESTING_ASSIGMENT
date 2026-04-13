package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//Omar Ahmed Salama 2022170937
public class CustomerConfirmationPage {
    WebDriver driver;
    By successMsg = By.xpath("//p[@class='heading3']");
    public CustomerConfirmationPage(WebDriver driver) {
        this.driver = driver;
    }
    public String getSuccessMessage() {
        return driver.findElement(successMsg).getText();
    }
}