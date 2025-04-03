package Opencart.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Opencart.Testcases.BaseClass.driver;


public class BasePage {

    WebDriver driver;
    public BasePage(){

        this.driver= driver;
        PageFactory.initElements(driver,this);
    }



    public void WaittoelementtillAppear(By findby){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findby));


    }

    public void Waittoelementtillclickable(By findby) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement clickelement = wait.until(ExpectedConditions.elementToBeClickable(findby));
    }

    public void Waittoelementtillclick(By findby) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement clickelement = wait.until(ExpectedConditions.elementToBeClickable(findby));
    }




}




