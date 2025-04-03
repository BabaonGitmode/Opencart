package Opencart.Testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;

public class PracticeTest {

    public WebDriver driver;
    @Test
    public  void test1() throws Exception{
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName","mac");
        capabilities.setCapability("platformName","chrome");
        driver = new RemoteWebDriver(new URL("http://192.168.101.104:4444/"),capabilities);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://stage-saarathi.theloan24.in/");
        System.out.printf("navigated to url");
    }
}
