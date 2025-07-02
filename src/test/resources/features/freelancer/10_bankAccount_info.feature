Feature: Bank Account Info Feature

  @freelancer
  Scenario Outline: Verify that the user can add back account info
    Given I am in the Bank Account Info Tab
    Then I enter all the fields
    |beneficiaryName| beneficiaryAddress| accountNumber| bankName| bankAddress| swiftCode|
    |<beneficiaryName>|<beneficiaryAddress>|<accountNumber>|<bankName>|<bankAddress>|<swiftCode>|
    When I am going to click save button
    And I should see a success notification

    Examples:
      | beneficiaryName | beneficiaryAddress | accountNumber | bankName       | bankAddress       | swiftCode |
      | John Doe        | 123 Elm Street     | 1234567890    | ABC Bank       | 456 Oak Avenue    | ABCDUS33  |

  @freelancer
    Scenario Outline: Verify that the user can update the bank account information
      Given I am in the Bank Account Info Tab
      Then I modify the bank details
      | accountNumber | bankName|
      |<accountNumber>|<bankName>|
      When I am going to click save button
      And I should see the updated bank account details
        | accountNumber | bankName|
        |<accountNumber>|<bankName>|

      Examples:
      |accountNumber|bankName|
      |0987654321   |BDO Bank|







