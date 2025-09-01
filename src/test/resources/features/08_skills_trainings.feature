Feature: Skills and Trainings Tab Feature

  As a freelancer
  I want to add, edit, and delete my skills and trainings
  So that I can showcase my expertise accurately in my profile

  Background:
    Given logged-in user as 'freelancer'
    When I am in the skill training tab

  @freelancer
  Scenario Outline: Verify that the user can add skills/training
    Then add the new skill by clicking the add new button
    And filling up the add new skill form
      | skill | proficiency |
      |<skill>|<proficiency>|
    Then a pop-up notification should be displayed
    And the added skills '<skill>' should be displayed

    Examples:
      | skill | proficiency |
      | Playwright | Advanced  |

  @freelancer
  Scenario Outline: Verify that the user can edit the added skills/training.
    Then click the edit icon on the desired '<skill>'
    And filling up the add new skill form
      | skill | proficiency |
      |<skillReplacement>|<proficiency>|
    Then a pop-up notification should be displayed
    And the added skills '<skillReplacement>' should be displayed

    Examples:
      | skill | proficiency | skillReplacement |
      | Playwright  | Advanced    | Cypress        |

  @freelancer
  Scenario Outline: Verify that the user can delete skills/training.
    And click the delete icon on the desired skill '<skill>'
    Then a pop up-notification should be display for the success deletion

    Examples:
      | skill | proficiency |
      | Cypress | Advanced    |

  @freelancer
  Scenario: Verify that the user cannot add empty skills.
    Then add the new skill by clicking the add new button
    And filling-in the skill input with empty
    Then the system should not add empty skills