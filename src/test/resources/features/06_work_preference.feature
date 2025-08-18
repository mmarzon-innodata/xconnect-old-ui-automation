Feature: Work Preferences Tab Feature

  As a freelancer
  I want to complete and verify the Work Preferences section
  So that my availability, rates, and job interests are accurately saved

  Background:
    Given logged-in user as 'freelancer'
    When I am in the work preferences tab

  @freelancer
  Scenario Outline: Fill and Verify Work Preferences Tab
    Then I fill-in the availability details
      | hoursPerDay   | schedule     |
      | <hoursPerDay> | <schedule>   |

    And I fill-in the rate details
      | rate   | ratePref  |
      | <rate> | <ratePref>|

    And I select job interests
      | jobInterests        |
      | <jobInterests>      |
      | <jobInterests2>      |
    Then click the next button to save
    And I verify the availability details
      | hoursPerDay   | schedule     |
      | <hoursPerDay> | <schedule>   |

    And I verify the rate details
      | rate   | ratePref  |
      | <rate> | <ratePref>|

    And I verify the selected job interests
      | <jobInterests> |
      | <jobInterests2> |

    Examples:
      | hoursPerDay | schedule     | rate  | ratePref | jobInterests        | jobInterests2 |
      |30| Night Shift  | 100 | per Hour | Accounting  | Agriculture   |
