Feature: Language Known Tab Feature

  @freelancer
  Scenario Outline: Verify user can add new language
    Given I am on the Language Known tab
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
    Given I am on the Language Known tab
    Then I verify the language was added
      | language   | proficiency     | speakerType |
      | <language> | <proficiency>   | <speakerType> |

    Examples:
      | language | proficiency | speakerType |
      | Afrikaan | Intermediate    | Native      |

