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
      | language | proficiency | speakerType |
      | Afrikaan | Intermediate    | Native      |
  @freelancer
  Scenario Outline: Language should be deletable from the list
    Given I am in the Language Known Tab
    When I delete the language
      | language |
      | <language> |
    Then The "<language>" should no longer appear in the list

    Examples:
      | language | proficiency | speakerType |
      | Afrikaan | Intermediate    | Native      |