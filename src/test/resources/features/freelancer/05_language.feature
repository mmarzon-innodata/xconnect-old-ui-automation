Feature: Edit Language Known

  As a freelancer
  I want to edit and delete my known languages
  So that my profile stays up to date

  Background:
    Given logged-in user as 'freelancer'
    When I am in the Language Known Tab

  @freelancer
  Scenario Outline: Changes should be saved and reflected in the UI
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
    When I delete the language
      | language |
      | <language> |
    Then The "<language>" should no longer appear in the list

    Examples:
      | language | proficiency | speakerType |
      | Afrikaan | Intermediate    | Native      |
