Feature: Profile Overview
  Scenario Outline: Verify that the user can put profile overview
    Given I am in User Profile page
    And I click on the profile overview edit button
    When I enter my profile overview description
      |description|
      |<description>|
    And I click on the update button
    Then I should see a success message for adding profile overview
    And I should see the added profile overview description
      |description|
      |<description>|

    Examples:
      | description                       |
      | I am a passionate QA professional |

    Scenario Outline: Verify that the user can update profile overview
      Given I am in User Profile page
      And I click on the profile overview edit button
      When I update my profile overview description
      |description|
      |<description>|
      And I click on the update button
      Then I should see the updated profile overview
        |description|
        |<description>|

      Examples:
      |description|
      |Software QA Engineer|




