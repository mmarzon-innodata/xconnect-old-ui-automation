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
      | language | proficiency     | speakerType |
      | Filipino | Advanced        | Native      |
      | English  | Upper-intermediate        | Non-Native  |

  @freelancer
  Scenario Outline: Verify the added language details are correctly displayed
    Given I am on the Language Known tab
    And I click Add New Language
    And I enter language details
      | language   | proficiency     | speakerType |
      | <language> | <proficiency>   | <speakerType> |
    And I click save in language form
    Then I verify the language was added
      | language   | proficiency     | speakerType |
      | <language> | <proficiency>   | <speakerType> |

    Examples:
      | language | proficiency | speakerType |
      | Filipino | Intermediate    | Native      |
      | English  | Pre-intermediate    | Non-Native  |

