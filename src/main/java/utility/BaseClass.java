package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
   public static WebDriver driver;
    public void init()
    {
        System.setProperty("webdriver.chrome.driver","C:\\Automation testing project\\chromedriver-win32\\chromedriver.exe");
driver=new ChromeDriver();
driver.get("https://www.crowd4test.com/");
driver.manage().window().maximize();


    }
}
