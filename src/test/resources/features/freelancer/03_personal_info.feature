Feature: Personal Info Tab Feature

  As a freelancer
  I want to fill and verify my personal info tab
  So that my personal data is accurate and complete

  Background:
    Given logged-in user as 'freelancer'
    When I am in the personal info tab

  @freelancer
  Scenario Outline: Fill and Verify Personal Info Tab
    Then I fill-in the personal details
      |firstName|lastName|birthDate|gender|civilStatus|
      |<firstName>|<lastName>|<birthDate>|<gender>|<civilStatus>|
    And I fill-in the contacts details
      |emailAddress|phoneNumber|
      |<emailAddress>|<phoneNumber>|
    And I fill-in the address details
      |country|city|postCode|
      |<country>|<city>|<postCode>|
    Then I click the next button and verify
    Then navigate back to personal info tab
    And I verify the personal details
      |firstName|lastName|birthDate|gender|civilStatus|
      |<firstName>|<lastName>|<birthDate>|<gender>|<civilStatus>|
    And I verify the contacts details
      |emailAddress|phoneNumber|
      |<emailAddress>|<phoneNumber>|
    And I verify the address details
      |country|city|postCode|
      |<country>|<city>|<postCode>|

    Examples:
      |firstName|lastName|birthDate|gender|civilStatus|emailAddress|phoneNumber|country|city|postCode|
      |Marvin|Marvin|10/23/1994|Male|Single|sample@sample.com|0956231245123|Philippines|Cebu City|6000|
