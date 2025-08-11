package Opencart.Testcases;

import Opencart.PageObjects.HomePage;
import Opencart.PageObjects.LogInPage;
import Opencart.PageObjects.MyAccount;
import Opencart.Utilities.DataProviders;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TC_LoginDDT extends BaseClass {

    @Test(dataProvider="LoginData", dataProviderClass= DataProviders.class,groups = "DataDriven")
    public void VerifyLogIn(String Email, String pwd, String exp) {
        logger.info("Starting the Login DDT process");

        HomePage HP = new HomePage(driver);

        HP.Myaccount();
        HP.Login();


        LogInPage LP = new LogInPage(driver);

        LP.setTxtEmail(Email);
        LP.setTxtPassword(pwd);
        LP.setBtnSubmit();

        MyAccount ma = new MyAccount(driver);
        boolean msgvalidation = ma.setTxtvalidation();
        Assert.assertTrue(msgvalidation);

        if (exp.equalsIgnoreCase("Valid")) {
            if (msgvalidation == true) {
                ma.setBtnLogout();
                Assert.assertTrue(true);

            } else {
                Assert.fail();
            }
        }

        if (exp.equalsIgnoreCase("Invalid")) {

            if (msgvalidation == true) {
                ma.setBtnLogout();
                Assert.assertTrue(false);
            } else {
                Assert.assertTrue(true);
            }
        }

    }

}
