package Opencart.Testcases;

import Opencart.PageObjects.HomePage;
import Opencart.PageObjects.LogInPage;
import Opencart.PageObjects.Products;
import org.testng.annotations.Test;

public class TC_Purchase extends BaseClass {

    @Test() //groups = {"Sanity", "Master"}
    public void Purchase() throws InterruptedException {

        HomePage HP = new HomePage(driver);
        HP.Myaccount();
        HP.Login();
        logger.info("login link clicked");

        LogInPage LP = new LogInPage(driver);
        LP.setTxtEmail(p.getProperty("email"));
        LP.setTxtPassword(p.getProperty("password"));
        LP.setBtnSubmit();
        logger.info("submitted");


        Thread.sleep(5000);
        Products chckprod = new Products(driver);
        chckprod.tabletnav();
        chckprod.clickonproduct();
        chckprod.AddTOCart();
        chckprod.ItemsInCart();
        chckprod.Checkout();


    }


}
