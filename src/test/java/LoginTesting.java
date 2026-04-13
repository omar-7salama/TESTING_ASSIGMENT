import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.sql.Driver;

public class LoginTesting {

    By Email = By.name("email");
    By password = By.name("passwd");
    By signin = By.name("SubmitLogin");

    WebDriver driver;

    @Parameters("browser")
    @BeforeClass
    public void setup(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver() ;
        }
        driver.get(" https://demo.guru99.com/test/login.html");

    }

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][]{
                {"test@mail.com", "123", "Invalid email or password."},
                {"test@mail.com", "152", "https://demo.guru99.com/test/success.html"}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String email, String pass, String excpected) throws InterruptedException {

        driver.findElement(Email).sendKeys(email);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(signin).click();


        Thread.sleep(7000);
        String ActualURL = driver.getCurrentUrl();
        driver.get(" https://demo.guru99.com/test/login.html");
        Assert.assertEquals(excpected, ActualURL,"Valid URL navigation");


    }
}