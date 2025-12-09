package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import utility.BaseClass;

public class Signuppage extends BaseClass {
    public Signuppage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath="//select[@ng-model='profession']")
    WebElement profession;
    @FindBy(xpath="//input[@id='usr_firstname']")
    WebElement firstname;
    @FindBy(xpath="//input[@id='usr_lastname']")
    WebElement lastname;
    @FindBy(xpath="//button[text()='Sign Up']")
    WebElement btnSignup;

    public void enterprofession() throws InterruptedException {
        driver.navigate().to("https://www.crowd4test.com/platform/#/testersignup");
        Thread.sleep(5000);
        profession.click();
        Select select = new Select(profession);
        select.selectByVisibleText("Software Tester");
    }
    public void enterfirstname(String firstName) throws InterruptedException {
        firstname.sendKeys(firstName);
    }
public void enterlastname(String lastName) throws InterruptedException {
        lastname.sendKeys(lastName);
}
public void clickbtnSignup() {
        btnSignup.click();
}

}
