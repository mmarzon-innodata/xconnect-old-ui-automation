Feature: Work Experience Tab Feature

  As a freelancer
  I want to add, edit, delete, and validate my work experience entries
  So that my professional history is correctly managed in my profile

  Background:
    Given logged-in user as 'freelancer'
    When I am in the Work Experience Tab

  @freelancer
  Scenario Outline: Verify that the user can add work experience
    Then I click Add button
    When I fill-in all the fields
      | jobTitle | companyName | dateJoined | dateLeft | jobDescription |
      |<jobTitle>|<companyName>|<dateJoined>|<dateLeft>|<jobDescription>|
    And I will click the save button
    Then I should see a success message

    Examples:
      | jobTitle | companyName | dateJoined | dateLeft | jobDescription |
      |SDET | XXX Company, Inc | 2023 | 2025 | Deliver reliable software quality  |

  @freelancer
  Scenario Outline: Verify that the user can edit the work experience details.
    And I click Work Experience '<oldCompanyName>' edit button
    When I modify the work details
      |companyName|
      |<newCompanyName>|
    And I will click the save button
    Then I should see the updated work experience details
      | companyName |
      |<newCompanyName>|

    Examples:
      |newCompanyName| oldCompanyName |
      |Accenture   | XXX Company, Inc |

  @freelancer
  Scenario Outline: Verify that the user can delete work experience
    Then I delete the work experience
      |jobTitle|
      |<jobTitle>|
    Then The "<jobTitle>" should no longer display

    Examples:
      |jobTitle|
      |SDET|

  @freelancer
  Scenario Outline: Verify that the user cannot add empty work experience.
    Then I click Add button
    When I fill-in missing fields
      | jobTitle | companyName | dateJoined | dateLeft | jobDescription |
      |<jobTitle>|<companyName>|<dateJoined>|<dateLeft>|<jobDescription>|
    And I will click the save button
    Then I should see an error message

    Examples:
      | jobTitle | companyName | dateJoined | dateLeft | jobDescription |
      |[empty] | AMCS | 2023 | 2025 | Performed QA automation  |
