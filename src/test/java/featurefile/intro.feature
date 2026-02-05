Feature: Comparing two mobiles in flipkart

  Scenario: Click on mobile and filter by price and brand and click on any product
    Given User enter the url
    When Click on mobile
    Then Filter by brand and slide the price
    And Click on any product in search page

  Scenario: Screendhot thumbnail images and play video
    When Take screenshot of all thumbnail images
    Then Click on second thumbnail and play video
    And Get duration and wait till video ends

  Scenario: Compare product and validates similar product
    When Click on compare btn on first product
    And Click on any product in similar product
    Then Click second thumbnail in second product
    Then If video exist play video else take screenshot

  Scenario: Compare two product and take full screenshot
    When Click on compare btn on second product
    Then Click on compare 2 products btn
    Then Take full screenshot of comparison page

  Scenario: Social media links and video playback
    When Click on careers
    Then Click on youtube and play first video
    Then Mute video and skip video
    And Switch to previous tab click on twitter take full screenshot
