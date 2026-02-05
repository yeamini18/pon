package pompack;

import basepack.baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class careerpage extends baseclass {
    public static WebDriver driver;

    public careerpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }





    

    }
