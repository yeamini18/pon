package pompack;

import basepack.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.IOException;
import java.util.List;

public class secondprdctpage extends baseclass {

    public static WebDriver driver;

    public secondprdctpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public By secdthumb = By.xpath("(//div[contains(@class,'lSM2P2')])[2]");

    @FindBy(tagName = "iframe")
    List<WebElement>iframeee;


    @FindBy(xpath = "//button[@aria-label='Play']")
    WebElement videoplaybtn2;

    @FindBy(xpath = "//div[contains(@class,'RXQuYa')]")
    WebElement viewpath2;

    @FindBy(xpath = "//label[text( )='Compare']")
    WebElement seccompare;

    @FindBy(xpath = "//span[text( )='COMPARE']")
    WebElement compares;




public void secddthumbclk(){
    windoww(2);
    refreshpage();
    implicitywait();
    WebElement secdthumb2 = driver.findElement(secdthumb);
    secdthumb2.click();

    wait.until(ExpectedConditions.visibilityOf(viewpath2));

}
public void videoorimg() throws IOException, InterruptedException {
    playvideoortakescreeenshot(iframeee,videoplaybtn2,viewpath2);
}
public void secondcompare() {

    seccompare.click();
}
public void comparetwo(){

    compares.click();
}




}
