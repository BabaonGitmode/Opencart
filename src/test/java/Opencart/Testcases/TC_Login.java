package Opencart.Testcases;

import Opencart.PageObjects.HomePage;
import Opencart.PageObjects.LogInPage;
import Opencart.PageObjects.MyAccount;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TC_Login extends BaseClass {
    @Test() //groups = {"Sanity", "Master"}
    public void LogInCase() throws IOException {
        LogInPage LP = new LogInPage(driver);
        LP.LogIn();
        logger.info("login link clicked");

        MyAccount ma = new MyAccount(driver);
        boolean msgvalidation = ma.setTxtvalidation();
        Assert.assertTrue(msgvalidation);


    }
}
