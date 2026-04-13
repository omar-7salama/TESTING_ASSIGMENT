import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class EX3 {
    @BeforeGroups(groups = "Smoke")
    public void beforeSmoke() {
        System.out.println("Before Smoke");
    }
    @Test(groups = {"Smoke"})
    public void testHomepageLoads() {
        System.out.println("Checking if homepage loads");
    }
    @Test(groups = {"Smoke"})
    public void testLoginPageVisible() {
        System.out.println("Checking if login fields are visible");
    }
    @Test(groups = {"Smoke"})
    public void testFooterLinks() {
        System.out.println("Checking footer links");
    }
    @AfterGroups(groups = "Smoke")
    public void afterSmoke() {
        System.out.println("After Smoke");
    }


    @BeforeGroups(groups = "Regression")
    public void beforeRegression() {
        System.out.println("Before Regression");
    }
    @Test(groups = {"Regression"})
    public void testLoginValidCreds() {
        System.out.println("Testing valid login");
    }
    @Test(groups={"Regression"})
    public void testLoginInvalidCreds() {
        System.out.println("Testing valid login");
    }
    @Test(groups = {"Regression"})
    public void testPasswordReset() {
        System.out.println("Testing password reset");
    }
    @Test(groups = {"Regression"})
    public void testAccountBalance() {
        System.out.println("Verifying account balance");
    }
    @AfterGroups(groups = "Regression")
    public void afterRegression() {
        System.out.println("After Regression");
    }
}