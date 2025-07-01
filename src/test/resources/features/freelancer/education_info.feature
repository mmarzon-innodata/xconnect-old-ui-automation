Feature: Education Tab Feature

  @freelancer
  Scenario Outline: Verify that the user can add education history
    Given I am in the Education Tab Feature
    Then I click Add New Education button
    When I input all the fields
    |school|address|course|major|field|highestLevel|gpa|yearGraduated|
    |<school>|<address>|<course>|<major>|<field>|<highestLevel>|<gpa>|<yearGraduated>|
    And I click on save button
    Then I should see a success message for my added education

    Examples:
      |school|address|course|major|field|highestLevel|gpa|yearGraduated|
      |CTU|Cebu City|BSIT|Computer Programming|Information Technology|Bachelor|90|2023|

  @freelancer
  Scenario Outline: Verify that the user can edit the added education history
    Given I am in the Education Tab Feature
    Then I click the edit education history button
    When I modify the education history details
      |course|highestLevel|
      |<course>|<highestLevel>|
    And I click on save button
    Then I should see a success message for my added education
    Then I should see the updated education history
      |course|highestLevel|
      |<course>|<highestLevel>|

    Examples:
      |course|highestLevel|
      |Computer Science|Masteral|

  @freelancer
  Scenario Outline: Verify that the user can delete education history
    Given I am in the Education Tab Feature
    When I click the delete education details
      |course|
      |<course>|
    Then The "<course>" should no longer display in the list
    And I should see a success message for deletion of education details

    Examples:
      |course|
      |Computer Science|

  @freelancer
  Scenario Outline: Verify that the user cannot add empty education history
    Given I am in the Education Tab Feature
    Then I click Add New Education button
    When I fill-in missing education details
        |school|address|course|major|field|highestLevel|gpa|yearGraduated|
        |<school>|<address>|<course>|<major>|<field>|<highestLevel>|<gpa>|<yearGraduated>|
    And I click on save button
    Then I should see an error message when adding empty fields

    Examples:
        |school|address|course|major|field|highestLevel|gpa|yearGraduated|
        |[empty]|Cebu City|BSIT|Computer Programming|Information Technology|Bachelor|90|2023|

















