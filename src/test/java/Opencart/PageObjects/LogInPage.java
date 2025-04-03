package Opencart.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogInPage extends BasePage {

    public LogInPage(WebDriver driver) {
        this.driver=driver;
        PageFactory.initElements(driver,this);

       // super();
    }



    @FindBy(id = "input-email")
    WebElement txtEmail;

    @FindBy(id="input-password")
    WebElement txtPassword;

    @FindBy(css = "input[value='Login']")
    WebElement btnSubmit;



    public void setTxtEmail(String mailid){
        txtEmail.sendKeys(mailid);
    }

    public void setTxtPassword(String paswrd){
        txtPassword.sendKeys(paswrd);
    }

    public void setBtnSubmit(){
        btnSubmit.click();
    }



}