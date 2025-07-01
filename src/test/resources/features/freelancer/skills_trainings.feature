Feature: Skills and Trainings Tab Feature

  @freelancer
  Scenario Outline: Verify that the user can add skills/training
    When I am in the skill training tab
    Then add the new skill by clicking the add new button
    And filling up the add new skill form
      | skill | proficiency |
      |<skill>|<proficiency>|
    Then a pop-up notification should be displayed
    And the added skills '<skill>' should be displayed

    Examples:
    | skill | proficiency |
    | tango | Advanced  |

  @freelancer
  Scenario Outline: Verify that the user can edit the added skills/training.
    When I am in the skill training tab
    Then click the edit icon on the desired '<skill>'
    And filling up the add new skill form
      | skill | proficiency |
      |<skillReplacement>|<proficiency>|
    Then a pop-up notification should be displayed
    And the added skills '<skillReplacement>' should be displayed

    Examples:
      | skill | proficiency | skillReplacement |
      | tango | Advanced    | tangoStar        |

  @freelancer
  Scenario Outline: Verify that the user can delete skills/training.
    When I am in the skill training tab
    Then click the delete icon on the desired '<skill>'
    And click the delete button of the prompt message
    Then a pop up-notification should be display for the success deletion

    Examples:
      | skill | proficiency |
      | tangoStar | Advanced    |

  @freelancer
  Scenario: Verify that the user cannot add empty skills.
    When I am in the skill training tab
    Then add the new skill by clicking the add new button
    And filling-in the skill input with empty
    Then the system should not add empty skills
