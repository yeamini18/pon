package stepdef;

import basepack.baseclass;
import io.cucumber.java.en.*;
import pompack.homepage;
import pompack.productpage;
import pompack.searchpage;
import pompack.secondprdctpage;

import java.io.IOException;


public class stepdefclass extends baseclass {

    homepage home = new homepage(driver);
    searchpage search = new searchpage(driver);
    productpage product = new productpage(driver);
    secondprdctpage product2=new secondprdctpage(driver);


    @Given("User enter the url")
    public void user_enter_the_url() {
        implicitywait();
        maximize();
        url("https://www.flipkart.com/");

    }

    @When("Click on mobile")
    public void click_on_mobile() {
        home.mobileclick();
    }

    @Then("Filter by brand and slide the price")
    public void filter_by_brand_and_slide_the_price() {
        home.movetoproducts();

    }

    @Then("Click on any product in search page")
    public void click_on_any_product_in_search_page() throws InterruptedException {
        search.clickappleproduct();
        Thread.sleep(1000);
        search.scrollDownpage();
        search.slidepricerage();
        search.iphonescrollandclick();
    }

    @When("Take screenshot of all thumbnail images")
    public void take_screenshot_of_all_thumbnail_images() throws IOException {
        product.handle();
//       product.firstthumbnailimages();
    }

    @Then("Click on second thumbnail and play video")
    public void click_on_second_thumbnail_and_play_video() throws InterruptedException {
       product.playvideo();
    }

    @Then("Get duration and wait till video ends")
    public void get_duration_and_wait_till_video_ends() throws InterruptedException {
        product.durationvideo();


    }

    @When("Click on compare btn on first product")
    public void click_on_compare_btn_on_first_product() {
        product.comparebtn();
    }

    @When("Click on any product in similar product")
    public void click_on_any_product_in_similar_product() throws InterruptedException {
        product.similarprod();
    }

    @Then("Click second thumbnail in second product")
    public void click_second_thumbnail_in_second_product() {
product2.secddthumbclk();
    }

    @Then("If video exist play video else take screenshot")
    public void if_video_exist_play_video_else_take_screenshot() throws IOException, InterruptedException {
product2.videoorimg();
    }

    @When("Click on compare btn on second product")
    public void click_on_compare_btn_on_second_product() throws InterruptedException {

product2.secondcompare();


    }

    @Then("Click on compare {int} products btn")
    public void click_on_compare_products_btn(Integer int1) throws InterruptedException {

product2.comparetwo();

    }

    @Then("Take full screenshot of comparison page")
    public void take_full_screenshot_of_comparison_page() {
    }

    @When("Click on careers")
    public void click_on_careers() {

    }

    @Then("Click on youtube and play first video")
    public void click_on_youtube_and_play_first_video() {

    }

    @Then("Mute video and skip video")
    public void mute_video_and_skip_video() {

    }

    @Then("Switch to previous tab click on twitter take full screenshot")
    public void switch_to_previous_tab_click_on_twitter_take_full_screenshot() {

    }


}
