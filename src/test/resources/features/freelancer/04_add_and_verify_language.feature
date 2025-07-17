Feature: Language Known Tab Feature

  As a freelancer
  I want to add and verify languages in the Language Known tab
  So that my language proficiencies are accurately reflected

  Background:
    Given logged-in user as 'freelancer'
    When I am on the Language Known tab

  @freelancer
  Scenario Outline: Verify user can add new language
    And I click Add New Language
    And I enter language details
      | language   | proficiency     | speakerType |
      | <language> | <proficiency>   | <speakerType> |
    And I click save in language form

    Examples:
      | language | proficiency | speakerType |
      | Afrikaan | Intermediate    | Native      |

  @freelancer
  Scenario Outline: Verify the added language details are correctly displayed
    Then I verify the language was added
      | language   | proficiency     | speakerType |
      | <language> | <proficiency>   | <speakerType> |

    Examples:
      | language | proficiency | speakerType |
      | Afrikaan | Intermediate    | Native      |
