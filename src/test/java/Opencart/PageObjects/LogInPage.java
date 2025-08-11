package Opencart.PageObjects;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class LogInPage extends BasePage {
    public Properties p;
    public static Logger logger = LogManager.getLogger(LogInPage.class);
    WebDriver driver;

    public LogInPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "input-email")
    WebElement txtEmail;

    @FindBy(id = "input-password")
    WebElement txtPassword;

    @FindBy(css = "input[value='Login']")
    WebElement btnSubmit;

    public void setTxtEmail(String mailid) {
        if (txtEmail != null) {
            txtEmail.sendKeys(mailid);
        }
    }

    public void setTxtPassword(String paswrd) {
        if (txtPassword != null) {
            txtPassword.sendKeys(paswrd);
        }
    }

    public void setBtnSubmit() {
        if (btnSubmit != null) {
            btnSubmit.click();
        }
    }

    public void LogIn() throws IOException {
        FileReader file = new FileReader("src/config.properties");
        p = new Properties();
        p.load(file);

        HomePage HP = new HomePage(driver);
        HP.Myaccount();
        HP.Login();
        logger.info("login done");

        this.setTxtEmail(p.getProperty("email"));
        this.setTxtPassword(p.getProperty("password"));
        this.setBtnSubmit();
        logger.info("submitted");
    }
}