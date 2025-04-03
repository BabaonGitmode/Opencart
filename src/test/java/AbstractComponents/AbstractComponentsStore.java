package AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractComponentsStore {

    WebDriver localdriver;

    public AbstractComponentsStore(WebDriver remotedriver) {
        this.localdriver=remotedriver;
    }

    public void WaittoelementtillAppear(By findby){

        WebDriverWait wait = new WebDriverWait(localdriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findby));


    }

    public void Waittoelementtillclickable(By findby) {

        WebDriverWait wait = new WebDriverWait(localdriver, Duration.ofSeconds(10));
        WebElement clickelement = wait.until(ExpectedConditions.elementToBeClickable(findby));
    }

    public void Waittoelementtillclick(By findby) {

        WebDriverWait wait = new WebDriverWait(localdriver, Duration.ofSeconds(10));
        WebElement clickelement = wait.until(ExpectedConditions.elementToBeClickable(findby));
    }




}
