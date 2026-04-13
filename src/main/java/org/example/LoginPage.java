package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
//Omar Ahmed Salama 2022170937
public class LoginPage {
    WebDriver driver;

    By userName = By.name("uid");
    By password = By.name("password");
    By loginButton = By.name("btnLogin");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    public void setUserName(String s) {
        driver.findElement(userName).sendKeys(s);
    }

    public void setPassword(String s) {
        driver.findElement(password).sendKeys(s);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }


}