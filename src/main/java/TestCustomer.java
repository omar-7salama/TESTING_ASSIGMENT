//import org.example.CustomerConfirmationPage;
//import org.example.FundTransferPage;
//import org.example.LoginPage;
//import org.example.NewCustomerPage;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test.xml;
////Omar Ahmed Salama 2022170937
//public class TestCustomer
//{
//    WebDriver driver;
//    LoginPage login;
//    NewCustomerPage newCustomer;
//    CustomerConfirmationPage confirm;
//    FundTransferPage transfer;
//    @BeforeMethod
//    public void setup() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//    }
//    @Test.xml
//    public void test_FundTransfer() {
//        driver.get("https://demo.guru99.com/V4/");
//        login = new LoginPage(driver);
//        login.setUserName("mngr658728");
//        login.setPassword("ArAqYpE");
//        login.clickLogin();
//        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
//        transfer = new FundTransferPage(driver);
//        transfer.setPayerAccount("18126");
//        transfer.setPayeeAccount("18127");
//        transfer.setAmount("500");
//        transfer.setDescription("Test.xml Transfer");
//        transfer.clickSubmit();
//        Assert.assertTrue(
//                driver.findElement(By.xpath("//p[@class='heading3']"))
//                        .getText()
//                        .contains("Fund Transfer Details")
//        );
//    }
//    @Test.xml
//    public void test_NewCustomer() {
//        driver.get("https://demo.guru99.com/V4/");
//        login = new LoginPage(driver);
//        login.setUserName("mngr658728");
//        login.setPassword("ArAqYpE");
//        login.clickLogin();
//        driver.findElement(By.linkText("New Customer")).click();
//        newCustomer = new NewCustomerPage(driver);
//        confirm = new CustomerConfirmationPage(driver);
//        newCustomer.fillCustomerForm(
//                "Omarsalama", "01/01/2007", "Cairo", "Cairo", "Cairo", "246759", "01009966001", "khaledn" + System.currentTimeMillis() + "@gmail.com", "salama544"
//        );
//        newCustomer.clickSubmit();
//        Assert.assertTrue(
//                confirm.getSuccessMessage()
//                        .contains("Customer Registered Successfully")
//        );
//    }
//}