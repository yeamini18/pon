package pompack;

import basepack.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import java.io.IOException;
import java.util.List;

public class productpage extends baseclass {
    public static WebDriver driver;

    public productpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath ="//div[contains(@class,'lSM2P2')]")
    List<WebElement> imagelist;

    @FindBy(xpath ="//div[contains(@class,'RXQuYa')]")
    WebElement viewpath;

    public By secondthumb=By.xpath("(//div[contains(@class,'lSM2P2')])[2]");

   public By iframelocator = By.tagName("iframe");

   public By videoplybtn=By.xpath("//button[@aria-label='Play']");

   public By duration=By.xpath("//span[@class='ytp-time-duration']");

   @FindBy(xpath = "//label[text( )='Compare']")
   WebElement frstcompare;


   @FindBy(xpath = "//div[contains(text(),'You might be')]")
   WebElement youmight;

   @FindBy(xpath ="//div[@class='HLrka8']//descendant::div[@class='lWX0_T']" )
   WebElement secproduct;




    public void handle() {

        windoww(1);
    }

    public void firstthumbnailimages() throws IOException {
        counting(imagelist, viewpath);

    }


    public void playvideo() throws InterruptedException {
        refreshpage();
        implicitywait();
        WebElement secthum = driver.findElement(secondthumb);
        secthum.click();
        implicitywait();
        frameswitch(iframelocator);

        implicitywait();
        actionsusingelement(videoplybtn);
        WebElement plybtnn = driver.findElement(videoplybtn);
        plybtnn.click();
        Thread.sleep(3500);

    }
    public void durationvideo() throws InterruptedException {
        WebElement dduration=driver.findElement(duration);
totaldur(dduration);
    }


    public void comparebtn() {
        switchToDefault();
       implicitywait();
       frstcompare.click();
    }

public  void similarprod() throws InterruptedException {
        jsscrollusingElement(youmight);
    Thread.sleep(2000);
    jsscrollusingElement(secproduct);
    secproduct.click();

}











}






