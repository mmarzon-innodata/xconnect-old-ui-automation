Feature: Edit Language Known

  @freelancer
  Scenario Outline: Changes should be saved and reflected in the UI
    Given I am in the Language Known Tab
    Then I click the edit button
    When I modify the language details
      |language| proficiency |
      |<language>| <proficiency> |
    And I click the save button
    Then I should see the updated language details
      | language  | proficiency              |
      | <language> | <proficiency>          |

    Examples:
      | language | proficiency |
      | Japanese    | Advanced  |

  @freelancer
  Scenario Outline: Language should be deletable from the list
    Given I am in the Language Known Tab
    Then I click the delete button
    When I delete the language
      | language |
      | <language> |
    Then The "<language>" should no longer appear in the list
    And I should see a success message confirming deletion

    Examples:
    |language|
    |Japanese|