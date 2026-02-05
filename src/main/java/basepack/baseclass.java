package basepack;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class baseclass {

    public static WebDriver driver;
    public static Actions actions;
    public static JavascriptExecutor js;
    public static WebDriverWait wait;

    public static void browserlaunch() {

        driver = new ChromeDriver();
    }

    public static void url(String Url) {

        driver.get(Url);
    }

    public static void maximize() {

        driver.manage().window().maximize();
    }

    public static void implicitywait() {

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    public static void ss(String img) throws IOException {
        TakesScreenshot sc = (TakesScreenshot) driver;
        File screenshotAs = sc.getScreenshotAs(OutputType.FILE);
        File path = new File("C:\\Users\\Vignesh\\IdeaProjects\\flipkart\\target\\image" + img + ".png");
        FileUtils.copyFile(screenshotAs, path);
    }


    public static void ssusingforwebelement(WebElement element, String img) throws IOException {
        File screenshotAs = element.getScreenshotAs(OutputType.FILE);
        File path = new File("C:\\Users\\Vignesh\\IdeaProjects\\flipkart\\target\\image" + img + ".png");
        FileUtils.copyFile(screenshotAs, path);
    }

    public static void jsscrollusingElement(WebElement element) {
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()", element);

    }

    public static void jsscrollusingTO(int x, int y) {
        js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(" + x + "," + y + ")");
    }

    public static void jsclick(WebElement element) {
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click()", element);
    }


    public static void jsscrollusingBY(int x, int y) {
        js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(" + x + "," + y + ")");
    }

    public void waitscroll(WebElement ell) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()", ell);
    }

    public static void actionsInit() {
        actions = new Actions(driver);

    }

    public static void actionsusingelement(By locator) {
//WebElement e=wait.until(ExpectedConditions.elementToBeClickable(locator));
        WebElement e = driver.findElement(locator);
        actions.moveToElement(e).click().perform();
    }

    public static void windoww(int index) {
        Set<String> windowHandles = driver.getWindowHandles();
        List<String> tabs = new ArrayList<>(windowHandles);
        driver.switchTo().window(tabs.get(index));

    }


    public static void counting(List<WebElement> imagelist, WebElement viewpath) throws IOException {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        for (int i = 0; i < imagelist.size(); i++) {
            jsscrollusingBY(0, 70);
            WebElement picture = imagelist.get(i);
            actions.moveToElement(picture).pause(Duration.ofSeconds(2)).perform();
            wait.until(ExpectedConditions.visibilityOf(viewpath));
            ssusingforwebelement(viewpath, "ipnone16_image" + (i + 1));

        }
    }

    public static void refreshpage() {

        driver.navigate().refresh();
    }

    public static void videoclick(WebElement element) {

        element.click();
    }

    public WebElement waitforiframe(By locator) {
        return
                wait.until((ExpectedConditions.presenceOfElementLocated(locator)));

    }

    public static void frameswitch(By framelocator) {
//        WebElement frame1 = wait.until(ExpectedConditions.presenceOfElementLocated(framelocator));
        WebElement frame1 = driver.findElement(framelocator);
        driver.switchTo().frame(frame1);
    }


    public static void clickelement(WebElement element) {

        element.click();
    }

    public static void totaldur(WebElement duration) throws InterruptedException {
        String text = duration.getText();
        String[] parts = text.split(":");
        int minutes = Integer.parseInt(parts[0]);
        int seconds = Integer.parseInt(parts[1]);
        int totalseconds = (minutes * 60) + seconds;
        System.out.println(totalseconds);
        Thread.sleep(totalseconds * 1000);
    }

    public void switchToDefault() {

        driver.switchTo().defaultContent();
    }

    public static void youtubetotalduration(WebElement duration) throws InterruptedException {

        String text1 = duration.getText();
        String[] parts1 = text1.split(":");
        int minutes1 = Integer.parseInt(parts1[0]);
        int seconds1 = Integer.parseInt(parts1[1]);
        int totalseconds1 = (minutes1 * 60) + seconds1;
        System.out.println(totalseconds1);
        int target1 = totalseconds1 - 10;

        js.executeScript("document.querySelector('video').current Time=arguments[0];", target1);
        Thread.sleep(4000);

    }

    public void playvideoortakescreeenshot(List<WebElement> iframeee, WebElement videoplaybtn2, WebElement viewpath2) throws InterruptedException, IOException {

        if (iframeee.size() > 0) {

            System.out.println("found you tube");
            driver.switchTo().frame(iframeee.get(0));

            wait.until(ExpectedConditions.elementToBeClickable(videoplaybtn2));
            actions.moveToElement(videoplaybtn2).click().perform();
            Thread.sleep(3000);
            driver.switchTo().defaultContent();
        } else {
            System.out.println("not found you tube video");
            wait.until(ExpectedConditions.visibilityOf(viewpath2));
            ssusingforwebelement(viewpath2, "takessimg");

        }

    }
        public static void quit () throws InterruptedException {
            Thread.sleep(1000);
//        driver.quit();
        }

    }




























