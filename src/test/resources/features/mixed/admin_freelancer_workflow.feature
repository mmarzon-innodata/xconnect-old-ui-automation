Feature: Mixed Admin and Freelancer Workflow

  @mixed
  Scenario: Admin approves freelancer profile after freelancer completes it
    # Freelancer creates profile
    Given I am logged in as a freelancer
    And I am in the personal info tab
    Then I fill-in the personal details
      | firstName | lastName | birthDate | gender | civilStatus |
      | John      | Doe      | 01/15/1990| Male   | Single      |
    And I fill-in the contacts details
      | emailAddress      | phoneNumber   |
      | john@example.com  | 1234567890    |
    And I fill-in the address details
      | country     | city      | postCode |
      | Philippines | Cebu City | 6000     |
    Then I click the next button and verify

    # Admin reviews and approves the profile
    When I switch to admin user
    And I am on the admin user management page
    When I approve freelancer "John Doe"
    Then user "John Doe" should be visible in the list

    # Freelancer checks approved status
    When I switch to freelancer user
    And I am in the personal info tab
    Then I should see my profile is approved

  @mixed
  Scenario: Admin creates user then freelancer completes profile
    # Admin creates a new user account
    Given I am logged in as an admin
    And I am on the admin user management page
    When I add a new user
    And I create user account with details:
      | username | email           | userType   |
      | jane.doe | jane@example.com| freelancer |

    # Freelancer logs in and completes profile
    When I switch to freelancer user
    And I am in the personal info tab
    Then I fill-in the personal details
      | firstName | lastName | birthDate | gender | civilStatus |
      | Jane      | Doe      | 03/20/1992| Female | Married     |
    And I fill-in the contacts details
      | emailAddress      | phoneNumber   |
      | jane@example.com  | 0987654321    |
    Then I click the next button and verify

    # Admin verifies the completed profile
    When I switch to admin user
    And I am on the admin user management page
    When I search for user "jane.doe"
    Then user "jane.doe" should be visible in the list
    And user profile should be completed

  @mixed
  Scenario: Freelancer submits profile for review, admin provides feedback
    # Freelancer submits incomplete profile
    Given I am logged in as a freelancer
    And I am in the personal info tab
    Then I fill-in the personal details
      | firstName | lastName | birthDate | gender | civilStatus |
      | Bob       | Smith    | 05/10/1988| Male   | Single      |
    # Missing contact details intentionally
    Then I click the next button and verify

    # Admin reviews and provides feedback
    When I switch to admin user
    And I am on the admin user management page
    When I search for user "Bob Smith"
    And I provide feedback "Please complete contact information"
    And I change user status to "Needs Review"

    # Freelancer sees feedback and updates profile
    When I switch to freelancer user
    And I am in the personal info tab
    Then I should see admin feedback "Please complete contact information"
    And I fill-in the contacts details
      | emailAddress      | phoneNumber   |
      | bob@example.com   | 5555551234    |
    Then I click the next button and verify

    # Admin approves updated profile
    When I switch to admin user
    And I am on the admin user management page
    When I approve freelancer "Bob Smith"
    Then user "Bob Smith" should be visible in the list