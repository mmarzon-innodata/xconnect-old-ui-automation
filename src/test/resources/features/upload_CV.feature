Feature: Upload CV

  Scenario: Verify that the user is able to upload CV
    Given I am on the Upload CV modal
    When I choose a PDF file to upload
    And I click the Upload CV button
    Then I should see a success notification
    And the extracted data should populate the profile fields
    And the extracted fields should be highlighted in yellow