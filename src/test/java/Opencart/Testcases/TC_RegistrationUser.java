package Opencart.Testcases;

import Opencart.PageObjects.AccountRegistrationPage;
import Opencart.PageObjects.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class TC_RegistrationUser extends BaseClass {
    @Test() //groups = {"Regression","Master"}
    public void Registration() throws InterruptedException {

            logger.info("Starting the Registration process");
            try {
                    HomePage HP = new HomePage(driver);
                    HP.Myaccount();
                    HP.Register();
                    logger.info("clikced on register button");

                    AccountRegistrationPage ARP = new AccountRegistrationPage(driver);
                    ARP.setFirstname(name());
                    ARP.setLastname(name());
                    String mail = rndmail();
                    ARP.setEmail(mail + "@gmail.com");
                    ARP.setNumTelephone(9 + telephone());

                    String conpassword = password();

                    ARP.setTxtPassword(conpassword);
                    ARP.setTxtConfirmpassword(conpassword);
                    ARP.setChkAgree();
                    ARP.setBtnContinue();
                    logger.info("All details have been submitted");
                    System.out.println(conpassword);
                    System.out.println(mail + "@gmail.com");
                    System.out.println(9 + telephone());
                    System.out.println(ARP.setTxtcontent());

            }
            catch (Exception e) {
                    logger.error("Error during registration: " + e.getMessage());
                    Assert.fail("Registration failed due to an exception: " + e.getMessage());
            }


            //logger.error("Test case failed");
            //logger.debug("debug initiatd");



}}
