package pompack;

import basepack.baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;

public class sstwoproductcmprpage extends baseclass {
    public static WebDriver driver;

    public sstwoproductcmprpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()='Careers']")
    WebElement careerss;


    public void cmptwoproducttakess() throws IOException {

ss("sstwoproductcmprpage");
    }
    public void careerclk(){
        jsscrollusingElement(careerss);
        jsclick(careerss);
    }







}
