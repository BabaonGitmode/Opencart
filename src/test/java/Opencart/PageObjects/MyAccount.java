package Opencart.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount extends BasePage{
    public MyAccount(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "(//a[text()='Logout']) [2]")
    WebElement btnLogout;

    @FindBy(xpath = "//div[@id='content']/h2[1]")
    WebElement txtvalidation;


    public boolean setTxtvalidation() {
        System.out.println(txtvalidation.getText());
        return true;
    }


    public void setBtnLogout(){
        btnLogout.click();
    }
}
