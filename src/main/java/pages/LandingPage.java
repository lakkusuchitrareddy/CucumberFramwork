package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.BaseClass;

public class LandingPage extends BaseClass {

    public LandingPage(WebDriver driver) {
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//a[text()='Login']")
    WebElement loginButton;
    @FindBy(xpath = "//a[text()='Login']")
    WebElement loginButton1;
    @FindBy(xpath="//button[text()='Sign up']")
    WebElement signupButton;
    @FindBy(xpath = "//button[text()='Tester']")
    WebElement testerButton;
    @FindBy(xpath = "//p[normalize-space()='Are you a..']")
    WebElement frame;

    public void clickonlogin()
    {
        loginButton.click();
        driver.navigate().to("https://www.crowd4test.com/platform/#/login");
    }
 public void signup()
 {
    signupButton.click();
 }
 public void clickontester() throws InterruptedException {
Thread.sleep(5000);
    testerButton.click();

 }
  }

//p[normalize-space()='Are you a..']

