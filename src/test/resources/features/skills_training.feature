Feature: Skills/Training Tab Feature

  Scenario Outline: Verify that the user can add skills/training
    Given I am on the Skills Training tab
    And I click Add New Skill
    And I enter skill details
      | skill    | proficiency |
      | <skill>  | <proficiency> |
    And I click save in skill form
    Then I should see the skill added
      | skill    | proficiency |
      | <skill>  | <proficiency> |
    And I should see a success toast for skills

    Examples:
      | skill       | proficiency |
      | JavaScript   | Advanced    |

  Scenario Outline: Verify that the user can edit the added skills/training
    Given I am on the Skills Training tab
    Then I click the edit skill icon
    Then I modify the skill details
      | skill    | proficiency |
      | <skill>  | <proficiency> |
    And I click save in skill form
    Then I should see the skill added
      | skill    | proficiency |
      | <skill>  | <proficiency> |
    And I should see a success toast for skills

    Examples:
      | skill     | proficiency |
      | Python    | Beginner    |

  Scenario Outline: Verify that the user can delete skills/training
    Given I am on the Skills Training tab
    Then I click the delete skill icon
    Then I confirm skill deletion
    Then The skill "<skill>" should not be visible
    And I should see a success toast for skills

    Examples:
      | skill     |
      | Python    |

  Scenario: Verify that the user cannot add empty skills
    Given I am on the Skills Training tab
    And I click Add New Skill
    Then I try to add an empty skill
    And I should not see the empty skill added
