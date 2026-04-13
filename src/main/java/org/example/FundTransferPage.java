package org.example;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
//Omar Ahmed Salama 2022170937
public class FundTransferPage {
    WebDriver driver;

    @FindBy(name = "payersaccount")
    WebElement payerAccount;

    @FindBy(name = "payeeaccount")
    WebElement payeeAccount;

    @FindBy(name = "ammount")
    WebElement amount;

    @FindBy(name = "desc")
    WebElement description;

    @FindBy(name = "AccSubmit")
    WebElement submitBtn;
    public FundTransferPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 15), this);
    }

    public void setPayerAccount(String s)   { payerAccount.sendKeys(s); }
    public void setPayeeAccount(String s)   { payeeAccount.sendKeys(s); }
    public void setAmount(String s)         { amount.sendKeys(s); }
    public void setDescription(String s)    { description.sendKeys(s); }
    public void clickSubmit()               { submitBtn.click(); }
}