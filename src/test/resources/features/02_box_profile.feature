Feature: Job Title, Profile Overview

  As a freelancer user
  I want to update my job title, profile overview, and profile photo
  So that my profile reflects my most recent information

  Background:
    Given logged-in user as 'freelancer'
    When I am in the profile page

  @freelancer
  Scenario Outline: Verify and update the profile job title
    And update the job title '<updateJobTitle>'
    Then the job title '<updateJobTitle>' should be updated

    Examples:
      | updateJobTitle |
      | Software Test Engineer  |

  @freelancer
  Scenario Outline: Verify that the user can update profile overview
    And update the profile overview to '<updateProfileOverview>'
    Then the profile overview '<updateProfileOverview>' should be updated

    Examples:
      | updateProfileOverview |
      | This is a test update of the profile overview |

  @freelancer
  Scenario Outline: Verify that user can upload profile photo
    And upload the profile photo '<photoFile>'
    Then the profile photo '<photoFile>' should be available

    Examples:
      | photoFile |
      | pexels-rodolfoclix-1615776.jpg |
