package Opencart.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends HomePage {

    public AccountRegistrationPage(WebDriver driver){

        super(driver);
    }

    @FindBy(id = "input-firstname")
    WebElement txtFirstname;

    @FindBy(id = "input-lastname")
    WebElement txtLastname;

    @FindBy(id = "input-email")
    WebElement txtEmail;

    @FindBy(id = "input-telephone")
    WebElement numTelephone;

    @FindBy(id = "input-password")
    WebElement txtPassword;

    @FindBy(id = "input-confirm")
    WebElement txtConfirmpassword;

    @FindBy(css = "input[type='checkbox']")
    WebElement chkAgree;

    @FindBy(css = "input[value='Continue']")
    WebElement btnContinue;

    @FindBy(css = "div[id='content'] h1")
    WebElement txtcontent;


    public void setFirstname(String Fname){
        txtFirstname.sendKeys(Fname);
    }

    public void setLastname(String Lname){
        txtLastname.sendKeys(Lname);
    }

    public void setEmail(String Email){
        txtEmail.sendKeys(Email);
    }

    public void setNumTelephone(String telephone){
        numTelephone.sendKeys(telephone);
    }

    public void setTxtPassword(String Password){
        txtPassword.sendKeys(Password);
    }

    public void setTxtConfirmpassword(String ConfirmPassword){
        txtConfirmpassword.sendKeys(ConfirmPassword);
    }

    public void setChkAgree(){
        chkAgree.click();
    }
    public void setBtnContinue(){
        btnContinue.click();
    }

    public String setTxtcontent(){
       String banner= txtcontent.getText();
       return banner;
    }


}
