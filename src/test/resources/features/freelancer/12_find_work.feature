Feature: Find Work Page Features

#  @admin
#  Scenario Outline: Pre-Conditions in Find Work Page - setting up the project, user access, and job post
#    Given I am in the admin landing page
#    Then setting-up the project for the admin user '<adminUser>' through the project creation
#    |projectCode|projectName|projectDescription|projectManager|clientName|deliveryUnit|buHead|contractApprover|
#    |TST_MRV|Test Automation Sample|A test automation test data|Marvin Marzon|Test Client|Test DU|Test BU|Marvin Marzon|
#    And setting-up the user access for the admin user '<adminUser>' through the user management
#    |firstName|lastName|email|projectCode|projectName|
#    |Marvin|Marzon|j3d@innodata.com|TST_MRV|Test Automation Sample|
#    Then setting-up the job post for the admin user '<adminUser>' through the job management
#    |jobName|projectCode|jobType|jobDescription|jobOverview|requiredNoHeads|dueData|paymentModel|rateInUSD|weeklyLimit|projectDuration|experienceLevel|workSchedule|educationAttainedLevel|educationCourseTaken|skillProficiency|skillName|location|languageName|languageProficiency|assessmentName|toolAppName|toolAppLink|interviewerLevel|interviewerName|contractLevel|contractApproverName|
#    |Test Automation Job|TST_MRV|Ongoing|Test automation data for job description|Test automation data for job overview|5|12/25/2026|Hourly|12|30 hours/week|365|Expert|Fixed|Masters|BS in Computer Science|Expert|Java|Philippines|Bahasa Indonesia|Advanced|General Topics Assessment|Playwright|https://sample.com|1|Abegail Minoza|1|Marvin Marzon|
#    Examples:
#    |adminUser|
#    |Marvin Marzon|


  ## Search Job scenarios ##
  Scenario Outline: Verify that the search function returns results based on partial keyword matches
    Given I am in the freelancer landing page
    When I enter '<keywords>' into the job search bar
    Then job listings should include titles or descriptions containing the keyword '<keywords>'
    Examples:
    |keywords|
    |soft    |
    |Software|
    |Dev     |

  Scenario Outline: Verify that the system handles cases where no jobs match the search query
    Given I am in the freelancer landing page
    When I enter an unlikely keyword '<keywords>' into the job search bar
    Then no job listings should be displayed
    And a message should indicate that no jobs match the search criteria
    Examples:
    |keywords|
    |dsjfjkdshfj|
    |dshfihsd   |

  ## Job Application Panel scenarios ##
  Scenario Outline: Verify that the applied job will be displayed from the job application panel
    Given I am in the freelancer landing page
    When a job application has already been submitted for '<jobTitle>'
    And I navigate to the Job Application Panel
    Then the job titled '<jobTitle>' should appear in the list of applied jobs
    Examples:
    |jobTitle|
    |Test Engineer|
    |Junior Front-End Developer|

  Scenario: Verify that the Job Application Panel shows only jobs the user has applied for
    Given I am in the freelancer landing page
    Then the panel should display only the jobs the user applied for
      |Test Engineer|
      |Junior Front-End Developer|
    And the panel should not display any jobs that were not applied for
      |Search Relevance Rater (App & Video)|
      |Software Engineer|

  ## Current Projects Scenarios
  Scenario Outline: Verify that the Current Project panel displays the correct active project only.
    Given I am in the freelancer landing page
    When apply for a specific job
      |<jobTitle>|
    And switch user as a/an 'admin'
    Then the freelancer user has been hired for a project
      |jobTitle|freelancerName|
      |<jobTitle>|<freelancerName>|
    And
    And the user opens the "Current Project" panel
    Then the panel should display key details of the active project
      |<jobTitle>|

    Examples:
      |jobTitle|freelancerName|
      |Test Engineer|Marvin Marvin|
      |Junior Front-End Developer|Marvin Marzon|

  Scenario: Verify that the Job Invites panel correctly shows when there are no invites.



