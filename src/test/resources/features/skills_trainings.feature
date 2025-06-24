Feature: Skills and Trainings Tab Feature

  Scenario Outline: Verify that the user can add skills/training
    When I am in the skill trainning tab
    Then add the new skill by clicking the add new button
    And filling up the add new skill form
      | skill | proficiency |
      |<skill>|<proficiency>|
    Then click the update button to save
    Then a pop-up notification should be displayed
    And the added skills/training should be displayed

    Examples:
    | skill | proficiency |
    | tango | Advanced    |

  Scenario Outline: Verify that the user can edit the added skills/training.
    When I am in the skill training tab
    Then click the edit icon on the desired record
      | skill | proficiency |
      |<skill>|<proficiency>|
    And filling up the add new skill form
      | skill | proficiency |
      |<skill>|<proficiency>|
    Then click the update button to save
    Then a pop-up notification should be displayed
    And the added skills/training should be displayed

    Examples:
      | skill | proficiency |
      | tango | Advanced    |

  Scenario Outline: Verify that the user can delete skills/training.
    When I am in the skill trainning tab
    Then then click the delete icon on the desired record
      | skill | proficiency |
      |<tango>|<Advanced>   |
    And click the delete button of the prompt button
    Then a pop up-notification should be display for the success deletion

    Examples:
      | skill | proficiency |
      | tango | Advanced    |

  Scenario: Verify that the user cannot add empty skills.
    When I am in the skill trainning tab
    Then add the new skill by clicking the add new button
    And filling-in the skill input with empty
    Then the system should not add empty skills
