package Opencart.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver, this);

        //super();
    }


    @FindBy(xpath = "//span[normalize-space()='My Account']")
    WebElement btnMycart;

    @FindBy(css = "a[href='https://tutorialsninja.com/demo/index.php?route=account/register']")
    WebElement btnRegister;

    By btnLogin =  By.cssSelector("a[href='https://tutorialsninja.com/demo/index.php?route=account/login']");

   // @FindBy(css = "a[href='https://tutorialsninja.com/demo/index.php?route=account/login']")
    //WebElement btnLogin;


    public void Myaccount() {
        btnMycart.click();
    }


    public void Register() {
        btnRegister.click();
    }

    public void Login() {
        WaittoelementtillAppear(btnLogin);
        driver.findElement(btnLogin).click();

    }


}
