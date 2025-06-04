Feature: Edit Language Known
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