Feature: WordPress Navigation Capstone

  Scenario: Verify WordPress download and photo search functionality

    Given User launches WordPress website
    Then User should verify page title

    When User mouse over Download & Extend and click Get WordPress
    Then User should see "Get WordPress" text in middle of page

    When User clicks Community and Photo Directory
    And User searches picture with "nature"
    Then User should see pictures displayed