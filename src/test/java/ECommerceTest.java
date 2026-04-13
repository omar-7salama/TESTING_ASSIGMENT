import org.example.FundTransferPage;
import org.example.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
//Omar Ahmed Salama 2022170937

public class ECommerceTest {


    @BeforeTest
    public void openWebSite() {
        System.out.println("Navigating to homepage...");
    }


    @Test(priority = 1)
    public void signUp() {
        System.out.println("Executing Sign Up...");
    }

    @Test(priority = 2)
    public void logIn() {
        System.out.println("Executing Login...");
    }

    @Test(priority = 3)
    public void addToCart() {
        System.out.println("Adding product to cart...");
    }

    @AfterTest
    public void logOut() {
        System.out.println("Logging out and closing browser.");
    }
}
