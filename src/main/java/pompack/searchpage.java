package pompack;

import basepack.baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class searchpage extends baseclass {

   public static WebDriver driver;

   public searchpage(WebDriver driver) {
       this.driver = driver;
       PageFactory.initElements(driver, this);

   }
    @FindBy(xpath = "//div[text( )='Apple']")
    WebElement apple;
    public void clickappleproduct() {

        apple.click();
    }

public void scrollDownpage(){
        jsscrollusingTO(0,1000);


}
@FindBy(xpath = "(//div[contains(@class,'G12X4V')])[1]")
    WebElement mini;
    public void slidepricerage() throws InterruptedException {
        actions.dragAndDropBy(mini, 150, 0).perform();
        Thread.sleep(1000);
    }
    @FindBy(xpath = "//div[contains(text(),'iPhone 16')]")
    WebElement iphone;
    public void iphonescrollandclick() throws InterruptedException {
        jsscrollusingElement(iphone);
        Thread.sleep(2000);
        jsclick(iphone);
    }


}
