package pompack;

import basepack.baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class homepage extends baseclass {

    public static WebDriver driver;

    public homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//span[text( )='Mobiles']")
    WebElement mobile;

    public  void mobileclick() {
        mobile.click();
    }

    @FindBy(xpath = "//div[text( )='Brand']")
    WebElement brand;

    public void movetoproducts() {
        actionsInit();
        actions.moveToElement(brand).perform();

    }



    }















