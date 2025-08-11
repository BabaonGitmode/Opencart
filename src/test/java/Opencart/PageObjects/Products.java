package Opencart.PageObjects;

import Opencart.Testcases.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Products extends BasePage {

    public Products(WebDriver driver) {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
      //  super();
    }

   By navTabbtn = By.xpath("//a[normalize-space()='Tablets']");

    @FindBy(css = "h4 a")
    WebElement productclick;


    @FindBy(xpath = "//button[normalize-space()='Add to Cart']")
    WebElement AddtoCart;

    @FindBy(id = "cart-total")
    WebElement itemscart;

    @FindBy(xpath = "//strong[normalize-space()='Checkout']")
    WebElement checkout;


    public void tabletnav() {
        WaittoelementtillAppear(navTabbtn);
        driver.findElement(navTabbtn).click();
    }

    public void clickonproduct(){
        productclick.click();
    }

    public void AddTOCart() {
        AddtoCart.click();
    }

    public void ItemsInCart() {
        itemscart.click();
    }

    public void Checkout() {
        checkout.click();
    }


}

