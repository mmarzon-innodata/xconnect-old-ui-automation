Feature: Profile Preview or Public View

  Scenario: Verify the public view or the profile view information
    Given I am in the profile page
    Then I fill-in the personal details
    And I fill-in the contacts details
    And I fill-in the address details
    And I click the next button and verify
    Then I am in the Language Known Tab
    And I click Add New Language
    And I enter language details
    And I click save in language form
    Then I am in the work preferences tab
    And I fill-in the availability details
    And I fill-in the rate details
    And I select job interests


