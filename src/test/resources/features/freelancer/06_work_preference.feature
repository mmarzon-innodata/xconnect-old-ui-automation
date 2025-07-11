Feature: Work Preferences Tab Feature

  @freelancer
  Scenario Outline: Fill and Verify Work Preferences Tab
    Given I am in the work preferences tab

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
      | 8 hours/week         | Night Shift  | 100 | per Hour | Accounting  | Agriculture   |
