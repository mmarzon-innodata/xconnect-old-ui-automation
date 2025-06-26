Feature: Work Experience Tab Feature
  Scenario Outline: Verify that the user can add work experience
    Given I am in the Work Experience Tab
    Then I click Add button
    When I fill-in all the fields
    | jobTitle | companyName | dateJoined | dateLeft | jobDescription |
    |<jobTitle>|<companyName>|<dateJoined>|<dateLeft>|<jobDescription>|
    And I will click the save button
    Then I should see a success message

    Examples:
    | jobTitle | companyName | dateJoined | dateLeft | jobDescription |
    |Automated Tester | Innodata Knowledge Services Inc. | 2023 | 2025 | Performed QA automation  |

    Scenario Outline: Verify that the user can edit the work experience details.
      Given I am in the Work Experience Tab
      Then I click Work Experience '<oldCompanyName>' edit button
      When I modify the work details
      |companyName|
      |<newCompanyName>|
      And I will click the save button
      Then I should see the updated work experience details
        | companyName |
        |<newCompanyName>|

      Examples:
      |newCompanyName| oldCompanyName |
      |Google   | Innodata Knowledge Services Inc.|

      Scenario Outline: Verify that the user can delete work experience
        Given I am in the Work Experience Tab
        When I delete the work experience
        |jobTitle|
        |<jobTitle>|
        Then The "<jobTitle>" should no longer display

        Examples:
        |jobTitle|
        |Automated Tester|

      Scenario Outline: Verify that the user cannot add empty work experience.
        Given I am in the Work Experience Tab
        Then I click Add button
        When I fill-in missing fields
          | jobTitle | companyName | dateJoined | dateLeft | jobDescription |
          |<jobTitle>|<companyName>|<dateJoined>|<dateLeft>|<jobDescription>|
        And I will click the save button
        Then I should see an error message
        Examples:
          | jobTitle | companyName | dateJoined | dateLeft | jobDescription |
          |[empty] | Accenture | 2023 | 2025 | Performed QA automation  |










