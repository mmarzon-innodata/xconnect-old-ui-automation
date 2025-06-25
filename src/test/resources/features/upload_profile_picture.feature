Feature: Upload Profile Picture

  Scenario: Verify that the user can upload a profile picture
    Given I am on the Upload Profile Picture modal
    When I choose an image file to upload
    And I click the Upload button

  Scenario: Verify uploaded profile picture persists after navigation
    Given I navigate to the Profile page
    Then I should see the uploaded profile picture displayed
