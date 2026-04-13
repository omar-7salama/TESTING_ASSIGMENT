package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//Omar Ahmed Salama 2022170937
public class NewCustomerPage {
    WebDriver driver;

    By customerName = By.name("name");
    By genderMale = By.xpath("//input[@value='m']");
    By dob = By.id("dob");
    By address = By.name("addr");
    By city = By.name("city");
    By state = By.name("state");   // ← add this
    By pin = By.name("pinno");
    By mobile = By.name("telephoneno");
    By email = By.name("emailid");
    By password = By.name("password");
    By submitBtn = By.name("sub");

    public NewCustomerPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillCustomerForm(String name, String dobVal, String addr, String cityVal, String stateVal, String pinVal, String mobileVal, String emailVal, String pwd) {
        driver.findElement(customerName).sendKeys(name);
        driver.findElement(genderMale).click();
        driver.findElement(dob).sendKeys(dobVal);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(city).sendKeys(cityVal);
        driver.findElement(state).sendKeys(stateVal);  // ← add this
        driver.findElement(pin).sendKeys(pinVal);
        driver.findElement(mobile).sendKeys(mobileVal);
        driver.findElement(email).sendKeys(emailVal);
        driver.findElement(password).sendKeys(pwd);
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }
}