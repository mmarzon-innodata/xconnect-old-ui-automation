Feature: Talent Invitation Feature

  Background:
    Given logged-in user as 'admin'

  @admin
  Scenario Outline: Verify user can send talent invitation
    Given the user is in talent invitation page
    When the user clicks the send invitation button
    And the user fills in the fields
      | firstName | lastName | emailAddress   |
      | <firstName> | <lastName> | <emailAddress> |
    Then the user clicks the send invite button
    And user should be added successfully
    Examples:
      | firstName | lastName | emailAddress        |
      | Katrina      | Halili   | haliliK@gmail.com |


  @admin
  Scenario Outline: Verify search user functionality
    Given the user is in talent invitation page
    When the user input data to search
      | firstName |
      | <firstName> |
    Then the search results should contain "<firstName>"
    Examples:
      | firstName |
      | Anya       |

  @admin
  Scenario Outline: Verify user count matches status in table
    Given the user is in talent invitation page
    When the user selects "<status>" from status filter
    Then the number of users should match the "<status>" status in the table
    Examples:
      | status     |
      | Invited    |
      | Registered |

  @admin
  Scenario: Resend invite for a user
    Given the user is in talent invitation page
    When the user selects user from the table
      | firstName | lastName |
      | Pochi | Snowy     |
      |   Belly   | Conrad     |
    And the user clicks resend invite
    Then a success notification should appear

  @admin
  Scenario Outline: Verify checkboxes are disabled for registered users
    Given the user is in talent invitation page
    When the user selects "<status>" from status filter
    Then all user checkboxes should be disabled
    Examples:
      | status     |
      | Registered |

  @admin
  Scenario: Verify system does not accept duplicate email when adding user to invite list
    Given the user is in talent invitation page
    When the user clicks the send invitation button
    And the user fills in the fields
      | firstName | lastName | emailAddress   |
      | Kim       | Chiu     | kimchi@gmail.com |
    Then I should see an error message for existing email

  @admin
  Scenario: Import users from file and send bulk invite
    Given the user is in talent invitation page
    When the user clicks the send invitation button
    And the user imports users from file "InviteUser (2).xlsx"
    Then a success invite notification should appear
