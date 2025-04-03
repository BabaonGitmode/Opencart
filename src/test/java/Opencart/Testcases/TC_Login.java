package Opencart.Testcases;

import Opencart.PageObjects.HomePage;
import Opencart.PageObjects.LogInPage;
import Opencart.PageObjects.MyAccount;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_Login extends BaseClass {
    @Test(groups = {"Sanity","Master"})
    public void LogIn(){
        HomePage HP= new HomePage(driver);
        HP.Myaccount();
        HP.Login();
        logger.info("login done");

        LogInPage LP= new LogInPage(driver);
        LP.setTxtEmail(p.getProperty("email"));
        LP.setTxtPassword(p.getProperty("password"));
        LP.setBtnSubmit();
        logger.info("submitted");

        MyAccount ma= new MyAccount(driver);
        boolean msgvalidation=ma.setTxtvalidation();
        Assert.assertTrue(msgvalidation);




    }
}
