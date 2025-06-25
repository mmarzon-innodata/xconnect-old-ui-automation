Feature: Job Title, Profile Overview

  Scenario Outline: Verify and update the profile job title
    When I am in the profile page
    And update the job title from 'jobTitle' to '<updateJobTitle>'
    Then the job title '<jobTitle>' should be updated

    Examples:
    | jobTitle | updateJobTitle |
    | Software QA Engineer | Software Test Engineer  |

  Scenario Outline: Verify that the user can update profile overview
    When I am in the profile page
    And update the profile overview to '<profileOverview>'
    Then the profile overview should be updated

    Examples:
    | profileOverview |
    | This is a test update of the profile overview |


