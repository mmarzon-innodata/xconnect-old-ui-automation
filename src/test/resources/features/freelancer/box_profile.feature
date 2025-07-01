Feature: Job Title, Profile Overview

  @freelancer
  Scenario Outline: Verify and update the profile job title
    When I am in the profile page
    And update the job title '<updateJobTitle>'
    Then the job title '<updateJobTitle>' should be updated

    Examples:
    | updateJobTitle |
    | Software Test Engineer  |
    | Software QA Engineer    |
    | Quality Analyst         |

  @freelancer
  Scenario Outline: Verify that the user can update profile overview
    When I am in the profile page
    And update the profile overview to '<updateProfileOverview>'
    Then the profile overview '<updateProfileOverview>' should be updated

    Examples:
    | updateProfileOverview |
    | This is a test update of the profile overview |
    | This a second test update of the profile overview |
    | This a third test update of the profile overview |

  @freelancer
  Scenario Outline: Verify that user can upload profile photo
    When I am in the profile page
    And upload the profile photo '<photoFile>'
    Then the profile photo '<photoFile>' should be available

    Examples:
    | photoFile |
    | pexels-rodolfoclix-1615776.jpg |
    | pexels-fotios-photos-3586765.jpg |
    | pexels-moh-adbelghaffar-771742.jpg |


